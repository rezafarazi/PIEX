package com.sorapp.jowncms.jowncms.Controllers.Application;

import com.sorapp.jowncms.jowncms.Middleware.UserAuthCheckMiddleware;
import com.sorapp.jowncms.jowncms.Models.exchange_orders_tbl;
import com.sorapp.jowncms.jowncms.Models.orders_tbl;
import com.sorapp.jowncms.jowncms.Repository.ExchangeOrders_Repo;
import com.sorapp.jowncms.jowncms.Service.ExchangeOrders.ExchangeOrders_Service;
import com.sorapp.jowncms.jowncms.Service.PDF.PDFService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.thymeleaf.TemplateEngine;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Controller
@RequestMapping("/User/Panel")
public class AppHistoryController
{

    @Autowired
    ExchangeOrders_Repo ExchangeOrdersRepo;

    @Autowired
    ExchangeOrders_Service ExchangeOrdersService;

    @Autowired
    private PDFService pdfService;



    @GetMapping("/History")
    public ModelAndView History(HttpServletRequest request)
    {
        ModelAndView result=new ModelAndView();

        result.setViewName("Application/history");
        List<exchange_orders_tbl> Orders = ExchangeOrdersRepo.GetUserOrders(UserAuthCheckMiddleware.getAuthenticatedUser(request).getId());

        result.addObject("Orders",Orders);
        result.addObject("title","PIEX | History");

        return result;
    }


    @GetMapping("/History/Cancel/{order_id}")
    public String OrderCancel(HttpServletRequest request, @PathVariable String order_id)
    {
        boolean OprationStatus = ExchangeOrdersService.GetCancelOrder(request,order_id);
        if (OprationStatus)
        {
            return "redirect:/User/Panel/History?message=Order Cancelled Successfully";
        }
        else
        {
            return "redirect:/User/Panel/History?message=Unable to Cancel Order";
        }
    }

    @GetMapping("/History/GetPDF/{order_id}")
    public ResponseEntity<?> OrderPDF(HttpServletRequest request, @PathVariable String order_id) {

        try
        {
            exchange_orders_tbl Order = ExchangeOrdersRepo.GetOrder(Long.parseLong(order_id));

            Map<String, Object> variables = new HashMap<>();
            variables.put("orderId", order_id);
            variables.put("name", Order.getUser_id().getName());
            variables.put("family", Order.getUser_id().getFamily());
            variables.put("value", Order.getTotal_value());
            variables.put("currencyType", Order.getCurrency_type());
            variables.put("dateTime", Order.getEdit_datetime());
            variables.put("commission", Order.getComission());
            variables.put("currencyEquivalent", Order.getValue_when_sell());
            variables.put("status", Order.getPayment_status());
            variables.put("generatedDate", LocalDate.now().toString());

            byte[] pdfBytes = null;

            if(Order.getSeller_user_id()!=null)
            {
                variables.put("sell_name", Order.getSeller_user_id().getName());
                variables.put("sell_family",Order.getSeller_user_id().getFamily());
                pdfBytes = pdfService.generatePdfFromHtmlTemplate("PDF/orderd", variables);
            }
            else
            {
                pdfBytes = pdfService.generatePdfFromHtmlTemplate("PDF/order", variables);
            }


            if (pdfBytes == null || pdfBytes.length == 0) {
                return ResponseEntity.notFound().build();
            }

            String token = pdfService.generateOneTimeToken();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "order-" + order_id + "-" + token + ".pdf");
            headers.setContentLength(pdfBytes.length);

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error generating PDF: " + e.getMessage());
        }
    }

    private String convertImageToBase64(String imagePath) throws IOException {
        byte[] imageBytes = Files.readAllBytes(Paths.get(imagePath));
        return Base64.getEncoder().encodeToString(imageBytes);
    }

}

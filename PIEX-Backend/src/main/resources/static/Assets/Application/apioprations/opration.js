var COMMISSION_CAD=0.0;
var COMMISSION_IRR=0.0;

var IRBank="";
var CABank="";

var CAD_VALUE;
var IRR_VALUE;

var MostPayCAD="";
var MostPayIRR="";

var LastCommission=0.0;
var LastValueForPay = 0.0;

var NextButtonInCreateBankAccountClickPay=false;
var NextButtonInCreateBankAccountClickPayTakeOrder=false;
var GetOnClickOnSubmitNewOrderr=false;
var NewBankAccountId="";
var NewBankAccountLocation="CAD";


function close_dialog(e)
{
    InUpdateMode=false;

    window.document.getElementById("exchange_bank_account_save_button").onclick = GetAddNewBankAccountHandle;

    var dialog_background_size=window.document.getElementById("dialog_background_size");
    var aj_dialog_content=window.document.getElementById("aj_dialog_content");
    var aj_dialog_new_order=window.document.getElementById("aj_dialog_new_order");
    var aj_dialog_new_edit_bank_account = window.document.getElementById("aj_dialog_new_edit_bank_account");
    var aj_dialog_take=window.document.getElementById("aj_dialog_take");
    var accept_commission_dialog = window.document.getElementById("accept_commission_dialog");

    dialog_background_size.style.display="none";
    aj_dialog_content.style.display="none";
    aj_dialog_new_order.style.display="none";
    aj_dialog_new_edit_bank_account.style.display="none";
    aj_dialog_take.style.display="none";
    accept_commission_dialog.style.display="none";

    window.document.getElementById("currency_value").value="";
    window.document.getElementById("currency_propose_input").value="";
}

function open_ajax_form_dialog(e,text,browser=false)
{
    var dialog_background_size=window.document.getElementById("dialog_background_size");
    dialog_background_size.style.display="flex";

    var aj_dialog_content=window.document.getElementById("aj_dialog_content");
    aj_dialog_content.style.display="block";

    if(browser)
    {
        aj_dialog_content.innerHTML="<iframe src='"+text+"' style='width: 100%;height: 100%;'></iframe>";
    }
    else
    {
        aj_dialog_content.innerHTML=text;
    }
}

function getAuthCookie(name) {
    const cookies = document.cookie.split(';');
    for (let cookie of cookies) {
        cookie = cookie.trim();
        if (cookie.startsWith(name + '=')) {
            return decodeURIComponent(cookie.substring(name.length + 1));
        }
    }
    return null;
}

/******************************Order start***************************/
var AllBankAccount = "";
function GetChangeOrderOprationEvent(e)
{
    var order_opration_type = window.document.getElementById("order_opration_type");
    var currency_account_name = window.document.getElementById("currency_account_name");

    if(AllBankAccount == "")
    {
        AllBankAccount = currency_account_name.innerHTML;
    }

    var AllBankAccountSPLIT = AllBankAccount.split("</option>")

    currency_account_name.innerHTML = "";
    currency_account_name.innerHTML+="<option value='AddNewBankAccount'>Add New Bank Account</option>";

    if(order_opration_type.value=="Sell")
    {
        for (var i = 0; i < AllBankAccountSPLIT.length; i++)
        {
            if(AllBankAccountSPLIT[i].includes("-CA"))
            {
                currency_account_name.innerHTML +=AllBankAccountSPLIT[i];
            }
        }
    }
    else if(order_opration_type.value=="Buy")
    {
        for (var i = 0; i < AllBankAccountSPLIT.length; i++)
        {
            if(AllBankAccountSPLIT[i].includes("-IR"))
            {
                currency_account_name.innerHTML +=AllBankAccountSPLIT[i];
            }
        }
    }

    //Get calculate
    CalculateCommission(this);
}


async function GetOpenNewOrderDialog(e)
{
    var dialog_background_size=window.document.getElementById("dialog_background_size");
    dialog_background_size.style.display="flex";

    //Get read bank accounts
    var BankAccounts = await GetReadAllBankAccounts(this);
    var BankAccountsData = JSON.parse(BankAccounts.data);
    var currency_account_name = window.document.getElementById("currency_account_name");
    currency_account_name.innerHTML="";
    currency_account_name.innerHTML+="<option value='AddNewBankAccount'>Add New Bank Account</option>";
    for(var i=0;i<BankAccountsData.length;i++)
    {
        currency_account_name.innerHTML+="<option value='"+BankAccountsData[i].id+"'>"+BankAccountsData[i].account_title+"-"+BankAccountsData[i].account_location+"</option>";
    }


    AllBankAccount = currency_account_name.innerHTML;
    GetChangeOrderOprationEvent(this);


    //Get Commissions
    var CommissionsApi=await GetReadAllCommissions(this);
    var CommissionsData = JSON.parse(CommissionsApi.data);
    var NewOrderDialogCommissionTopText = window.document.getElementById("NewOrderDialogCommissionTopText");




    //Get Currency VALUES
    var CurrencyHistoryApi=await GetReadCurrenciesHistoryValue(this);
    var CurrencyHistoryData = JSON.parse(CurrencyHistoryApi.data);

    CAD_VALUE = convertCurrency(1, 'IRR', 'CAD', parseFloat(CurrencyHistoryData.IRR));
    IRR_VALUE = CurrencyHistoryData.IRR;
    // console.log("CAD : "+CAD_VALUE);
    // console.log("IRR : "+IRR_VALUE);


    //Get Bank accounts
    IRBank=CommissionsData.iran_bank;
    CABank=CommissionsData.canada_bank;


    // Format CAD commission
    if (CommissionsData.commission_cad >= 100) {
        cadCommissionText = CommissionsData.commission_cad + " CAD";
    } else {
        cadCommissionText = CommissionsData.commission_cad + "%";
    }

// Format IRR commission
    if (CommissionsData.commission_irr >= 100) {
        irrCommissionText = CommissionsData.commission_irr + " IRR";
    } else {
        irrCommissionText = CommissionsData.commission_irr + "%";
    }

// Set the text
    NewOrderDialogCommissionTopText.innerText = "The commission is " + cadCommissionText + "For CAD AND " + irrCommissionText + "FOR IRR per order.";

    COMMISSION_CAD = CommissionsData.commission_cad;
    COMMISSION_IRR = CommissionsData.commission_irr;


    var aj_dialog_new_order=window.document.getElementById("aj_dialog_new_order");
    aj_dialog_new_order.style.display="block";
}

async function GetOnClickOnSubmitNewOrder(e)
{
    if(window.document.getElementById("receipt_input") != "") {

        //Get wait mode
        window.document.getElementById("accept_commission_dialog").style.display = "none";

        //Get create Bankaccount
        if(InUpdateMode == false) {
            await GetAddNewBankAccountHandle(e);
        }
        else {
            await sendBankAccountDataToAPIBalance(e,
                window.document.getElementById("currency_account_name").value,
                (window.document.getElementById("order_opration_type").value.trim()=="Sell")?
                    window.document.getElementById('currency_value').value.replaceAll(",", "").trim():
                    window.document.getElementById('currency_propose_input').value.replaceAll(",", "").trim()
            );
        }

        try {
            if (GetOnClickOnSubmitNewOrderr) {
                const formData = new FormData();
                formData.append('order_id', MachingOrderId + "");
                formData.append('receipt_code', window.document.getElementById("receipt_input").value);
                formData.append('account_id', NewBankAccountId);

                const response = await SendTakeDitalesApiByReceipt(formData);

                if (response.status === '200') {
                    // Redirect with success message
                    const currentUrl = window.location.href.split('?')[0]; // Remove existing query params
                    const newUrl = `${currentUrl}?message=Opration is Done.`;
                    window.location.href = newUrl;
                } else {
                    // console.log("sss");
                    throw new Error(response.status_message || 'Failed to save account information. Check KYC');
                }
            } else {
                var order_opration_type = window.document.getElementById("order_opration_type");
                var ReceiptImage = window.document.getElementById("ReceiptImage");
                var currency_value = window.document.getElementById("currency_value");
                var currency_type = window.document.getElementById("currency_type");
                var currency_account_name = window.document.getElementById("currency_account_name");
                var receipt_input = window.document.getElementById("receipt_input");

                if (currency_value.value == "" || currency_type.value == "" || currency_account_name == "") {
                    alert("Please Fill All Inputs")
                    return;
                }

                const formData = new FormData();
                if (document.getElementById('order_opration_type').value.trim() != "") {
                    formData.append('opration', document.getElementById('order_opration_type').value.trim());
                } else {
                    alert("Please ");
                    return;
                }

                formData.append('currency_value', document.getElementById('currency_value').value.replaceAll(",", "").trim());

                formData.append('currency_type', document.getElementById('currency_type').value.trim());

                if (BankAccountFilled) {
                    formData.append('currency_account_name', NewBankAccountId);
                } else {
                    formData.append('currency_account_name', document.getElementById('currency_account_name').value.trim());
                }


                // formData.append('mostpay_cad', MostPayCAD);
                // formData.append('mostpay_irr', MostPayIRR);
                // if (order_opration_type.value == "Sell") {
                //     formData.append('mostpay_cad', MostPayCAD);
                //     formData.append('mostpay_irr', window.document.getElementById("currency_propose_input").value.replaceAll(",", "").trim());
                // } else if (order_opration_type.value == "Buy") {
                //     formData.append('mostpay_cad', window.document.getElementById("currency_propose_input").value.replaceAll(",", "").trim());
                //     formData.append('mostpay_irr', MostPayIRR);
                // }

                formData.append('mostpay_cad', window.document.getElementById("currency_value").value.replaceAll(",", "").trim());
                formData.append('mostpay_irr', window.document.getElementById("currency_propose_input").value.replaceAll(",", "").trim());

                formData.append('receiptnumber', receipt_input.value);
                // formData.append('receiptimage', ReceiptImage.files[0]);


                // Send to API
                const response = await GetSendNewOrderToServer(formData);

                if (response.status === '200') {
                    // Redirect with success message
                    const currentUrl = window.location.href.split('?')[0]; // Remove existing query params
                    const newUrl = `${currentUrl}?message=Your order has been successfully placed.`;
                    window.location.href = newUrl;
                } else {
                    // console.log("sss");
                    throw new Error(response.status_message || 'Failed to save account information. Check KYC');
                }
            }
        } catch (e) {

        }
    }
    else
    {
        alert("Please fill in the required fields carefully.");
    }
}

function GetOnClickBackNewOrder()
{
    window.document.getElementById("aj_dialog_new_order").style.display="block";
    window.document.getElementById("accept_commission_dialog").style.display="none";
}

function GetOnChangeUploadReceiptImageEvent()
{
    var ReceiptImage=window.document.getElementById("ReceiptImage");

    if (ReceiptImage.files && ReceiptImage.files.length > 0) {
        // console.log("File chosen:", ReceiptImage.files[0].name);

        // Enable your button here
        document.getElementById("GetNextButtonOrderDone").disabled = false;
    } else {
        // console.log("No file chosen");
        document.getElementById("GetNextButtonOrderDone").disabled = true;
    }
}


function GetOnChangeUploadReceiptImageEvent2()
{
    if (window.document.getElementById("receipt_input").value!="") {
        document.getElementById("GetNextButtonOrderDone").disabled = false;
    } else {
        document.getElementById("GetNextButtonOrderDone").disabled = true;
    }
}

var totalAmount="0";

// Auto-format CAD input to include .00
function formatCADInput(inputElement) {
    let value = inputElement.value.replaceAll(",", "").trim();

    if (value === "" || isNaN(value)) {
        return;
    }

    // Check if it's CAD currency
    const currencyType = document.getElementById("currency_type").value;
    if (currencyType === "CAD") {
        // If no decimal point, add .00
        if (!value.includes(".")) {
            value = parseFloat(value).toFixed(2);
        } else {
            // If has decimal, ensure 2 decimal places
            value = parseFloat(value).toFixed(2);
        }
        inputElement.value = value;
    }
}

function CalculateCommission(e)
{
    // Get input values
    const amountInput = document.getElementById("currency_value");
    const currencyTypeSelect = document.getElementById("currency_type");
    const orderOperationType = document.getElementById("order_opration_type").value;

    var BankAccountAddress = window.document.getElementById("BankAccountAddress");
    var currency_propose = window.document.getElementById("currency_propose_input");
    var propose_title = window.document.getElementById("currency_propose_title");

    // Auto-format CAD amounts
    //formatCADInput(amountInput);

    const amount = parseFloat(amountInput.value.replaceAll(",",""));
    const currencyType = currencyTypeSelect.value.replaceAll(",","");

    // Validate input
    if (isNaN(amount) || amount <= 0) {
        // alert("Please enter a valid positive amount");
        return;
    }

    let finalAmount = 0;
    let commission = 0;
    let totalAmountCAD = 0;
    let equivalentIRR = 0;

    var NewOrderDialogCommissionBottomFinalText = window.document.getElementById("NewOrderDialogCommissionBottomFinalText");
    var NewOrderDialogCommissionBottomFinalTextRep = window.document.getElementById("NewOrderDialogCommissionBottomFinalTextRep");
    var NewOrderDialogCommissionBottomFinalTextRep_top = window.document.getElementById("NewOrderDialogCommissionBottomFinalTextRep_top");

    // Calculate based on operation type (Sell or Buy)
    if (orderOperationType === "Sell") {
        // For Sell operation, user enters CAD amount, commission calculated in CAD
        totalAmountCAD = amount;

        // Calculate commission in CAD
        if (COMMISSION_CAD >= 100) {
            // Fixed amount commission
            commission = COMMISSION_CAD;
        } else {
            // Percentage commission on CAD amount
            commission = (totalAmountCAD * COMMISSION_CAD) / 100;
        }

        finalAmount = commission;
        equivalentIRR = Math.round(totalAmountCAD * IRR_VALUE);

        // Set bank account address
        BankAccountAddress.innerText = "Canada Account\n"+CABank;

        // Set propose input
        if(currency_propose.value == "") {
            if (currencyType === "IRR") {
                propose_title.innerText = "At what price do you want to sell/buy? (By CAD)";
                currency_propose.value = formatNumberWithCommas(totalAmountCAD);
            } else {
                propose_title.innerText = "At what price do you want to sell/buy? (By IRR)";
                currency_propose.value = formatNumberWithCommas(equivalentIRR);
            }
        }

        // Total payment = amount + commission (all in CAD)
        let totalPayment = totalAmountCAD + commission;

        // Set payment text in CAD (with cents)
        window.document.getElementById("NewOrderDialogCommissionBottomFinalPAY").innerText =
            "Pay Now : " + totalPayment.toFixed(2) + " CAD";

        // Configure bank account fields for Sell (need IRR account to receive money)
        NewBankAccountLocation = "CAD";
        window.document.getElementById("account_clear_code").value = "";
        window.document.getElementById("account_clear_code").disabled = false;
        window.document.getElementById("account_number").value = "-";
        window.document.getElementById("account_number").disabled = true;

        // Set commission display text
        NewOrderDialogCommissionBottomFinalText.innerText =
            "Pay Now " + commission.toFixed(2) + " CAD in commission. \nFinal total to pay: " + totalPayment.toFixed(2) + " CAD";
        NewOrderDialogCommissionBottomFinalTextRep_top.innerText =
            "Payable Amount: " + (totalPayment - commission).toFixed(2) + " CAD";
        NewOrderDialogCommissionBottomFinalTextRep.innerText =
            "PiEx Commission: " + ((COMMISSION_CAD >= 100) ? COMMISSION_CAD.toFixed(2) + " CAD" : (COMMISSION_CAD + "%")) + " - " + commission.toFixed(2) + " CAD";

    } else if (orderOperationType === "Buy") {
        // For Buy operation, user enters CAD amount, commission calculated in IRR
        totalAmountCAD = amount;

        if(currency_propose.value == "") {
            equivalentIRR = Math.round(totalAmountCAD * IRR_VALUE);
        }
        else{
            equivalentIRR = parseInt(currency_propose.value.replaceAll(",",""));
        }

        console.log(equivalentIRR);


        // Calculate commission in IRR
        if (COMMISSION_IRR >= 100) {
            // Fixed amount commission in IRR
            commission = COMMISSION_IRR;
        } else {
            // Percentage commission on IRR equivalent amount
            commission = Math.round((equivalentIRR * COMMISSION_IRR) / 100);
        }

        console.log(commission);

        finalAmount = commission;

        // Set bank account address
        BankAccountAddress.innerText = "Iran Account \n"+IRBank;

        // Set propose input
        if(currency_propose.value == "") {
            if (currencyType === "IRR") {
                propose_title.innerText = "At what price do you want to sell/buy? (By CAD)";
                currency_propose.value = formatNumberWithCommas(totalAmountCAD);
            } else {
                propose_title.innerText = "At what price do you want to sell/buy? (By IRR)";
                currency_propose.value = formatNumberWithCommas(equivalentIRR);
            }
        }

        // Total payment = IRR equivalent + commission (all in IRR)
        let totalPaymentIRR = equivalentIRR + commission;

        // Set payment text in IRR (no cents for IRR)
        window.document.getElementById("NewOrderDialogCommissionBottomFinalPAY").innerText =
            "Pay Now : " + formatNumberWithCommas(totalPaymentIRR) + " IRR";

        // Configure bank account fields for Buy (need CAD account to receive money)
        NewBankAccountLocation = "IRR";
        window.document.getElementById("account_clear_code").value = "-";
        window.document.getElementById("account_clear_code").disabled = true;
        window.document.getElementById("account_number").value = "";
        window.document.getElementById("account_number").disabled = false;

        // Set commission display text
        NewOrderDialogCommissionBottomFinalText.innerText =
            "Pay Now " + formatNumberWithCommas(commission) + " IRR in commission. \nFinal total to pay: " + formatNumberWithCommas(totalPaymentIRR) + " IRR";
        NewOrderDialogCommissionBottomFinalTextRep_top.innerText =
            "Payable Amount: " + formatNumberWithCommas(totalPaymentIRR - commission) + " IRR";
        NewOrderDialogCommissionBottomFinalTextRep.innerText =
            "PiEx Commission: " + ((COMMISSION_IRR >= 100) ? formatNumberWithCommas(COMMISSION_IRR) + " IRR" : (COMMISSION_IRR + "%")) + " - " + formatNumberWithCommas(commission) + " IRR";
    }

    // Set public commission values
    LastCommission = finalAmount;
    LastValueForPay = equivalentIRR;
    MostPayCAD = totalAmountCAD;
    MostPayIRR = equivalentIRR;
}

function CalculateCommission2(e)
{
    var currency_propose_input = window.document.getElementById("currency_propose_input");
    var NewOrderDialogCommissionBottomFinalText = window.document.getElementById("NewOrderDialogCommissionBottomFinalText");
    var NewOrderDialogCommissionBottomFinalTextRep=window.document.getElementById("NewOrderDialogCommissionBottomFinalTextRep");
    var currency_type=window.document.getElementById("currency_type").value;

    if(currency_type == "CAD")
    {
        MostPayIRR = currency_propose_input.value;
        // console.log("Please pay "+MostPayCAD+" CAD ("+formatNumberWithCommas(currency_propose_input.value)+" IRR) to the account below and upload the receipt.");
        NewOrderDialogCommissionBottomFinalTextRep.innerText = "Please pay "+MostPayCAD+" CAD ("+formatNumberWithCommas(currency_propose_input.value)+" IRR) to the account below and upload the receipt.";
    }
    else if(currency_type == "IRR")
    {
        MostPayCAD = currency_propose_input.value;
        // console.log("Please pay "+currency_propose_input.value+" CAD ("+formatNumberWithCommas(MostPayIRR)+" IRR) to the account below and upload the receipt.");
        NewOrderDialogCommissionBottomFinalTextRep.innerText = "Please pay "+currency_propose_input.value+" CAD ("+formatNumberWithCommas(MostPayIRR)+" IRR) to the account below and upload the receipt.";
    }
    NewOrderDialogCommissionBottomFinalText.style.display="none";
}


function GetOpenCommissionAcceptDialog()
{
    if(window.document.getElementById("currency_value").value != "" && window.document.getElementById("currency_propose_input").value != "")
    {
        var currency_account_name = window.document.getElementById("currency_account_name").value;

        if (currency_account_name == "AddNewBankAccount")
        {
            NextButtonInCreateBankAccountClickPay = true;
            window.document.getElementById("exchange_bank_account_cancel_button").innerText = "Back";
            window.document.getElementById("aj_dialog_new_order").style.display = "none";
            window.document.getElementById("aj_dialog_new_edit_bank_account").style.display = "block";
        }
        else
        {
            NextButtonInCreateBankAccountClickPay = false;
            window.document.getElementById("exchange_bank_account_cancel_button").innerText = "Cancel";
            window.document.getElementById("aj_dialog_new_order").style.display = "none";
            window.document.getElementById("accept_commission_dialog").style.display = "block";
        }
    }
    else
    {
        alert("Please fill in the required fields carefully.");
    }
}


function GetAddNewBankAccountCancelHandle(e)
{
    var button_event = window.document.getElementById("exchange_bank_account_cancel_button").innerText;
    if(button_event == "Cancel")
    {
        close_dialog(e);
    }
    else
    {
        NextButtonInCreateBankAccountClickPay=false;
        window.document.getElementById("exchange_bank_account_cancel_button").innerText="Cancel";
        window.document.getElementById("aj_dialog_new_order").style.display = "block";
        window.document.getElementById("aj_dialog_new_edit_bank_account").style.display = "none";
    }
}


async function GetReadAllBankAccounts(e)
{
    const API_URL = '/api/v1/GetMyBankAccountData';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'GET'
    });

    if (!response.ok) {
        const errorText = await response.text();
        throw new Error(`HTTP error! status: ${response.status}, response: ${errorText}`);
    }

    return await response.json();
}

async function GetReadCurrenciesHistoryValue(e)
{
    const API_URL = '/api/v1/CAD';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'GET'
    });

    if (!response.ok) {
        const errorText = await response.text();
        throw new Error(`HTTP error! status: ${response.status}, response: ${errorText}`);
    }

    return await response.json();
}

async function GetReadAllCommissions(e)
{
    const API_URL = '/api/v1/Settings';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'GET'
    });

    if (!response.ok) {
        const errorText = await response.text();
        throw new Error(`HTTP error! status: ${response.status}, response: ${errorText}`);
    }

    return await response.json();
}

async function GetSendNewOrderToServer(formData) {

    const API_URL = '/api/v1/GetAddNewOrder';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'POST',
        body: formData
    });

    if (!response.ok) {
        const errorData = await response.json().catch(() => ({}));
        throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
    }

    return await response.json();
}

/******************************Order end***************************/

/******************************Bank account start***************************/
var InUpdateMode=false;
var UpdateItemId=0;

function GetAddNewBankAccount(e)
{
    var dialog_background_size=window.document.getElementById("dialog_background_size");
    dialog_background_size.style.display="flex";

    var aj_dialog_new_edit_bank_account=window.document.getElementById("aj_dialog_new_edit_bank_account");
    aj_dialog_new_edit_bank_account.style.display="block";
}

async function ChangeBankAccountDitalesEvent(e)
{

    try {
        const formData = new FormData();

        if (InUpdateMode) {
            formData.append('id', UpdateItemId);
        }

        formData.append('account_title', document.getElementById('account_title').value.replaceAll(",", "").trim());
        formData.append('account_e_transfer', document.getElementById('account_number').value.replaceAll(",", "").trim());
        formData.append('account_shaba', document.getElementById('account_clear_code').value.replaceAll(",", "").trim());
        formData.append('account_username', document.getElementById('account_user_name').value.trim());

        // Send to API
        const response = await sendChangeBankAccountDitales(formData);

        // Restore button state
        // saveButton.textContent = originalText;
        // saveButton.disabled = false;

        if (response.status === '200') {
            if (BankAccountFilled) {
                NewBankAccountId = JSON.parse(response.data).id;
                //console.log(NewBankAccountId);

                return;
            } else {
                // Redirect with success message
                const currentUrl = window.location.href.split('?')[0]; // Remove existing query params
                const newUrl = `${currentUrl}?message=Operation is Successful.`;
                window.location.href = newUrl;
            }
        } else {
            throw new Error(response.status_message || 'Failed to save account information,Check KYC');
        }
    }
    catch (e) {
        console.log("Error : "+e.message)
    }

}

var BankAccountFilled = false;
async function GetAddNewBankAccountHandle(e)
{
    if(window.document.getElementById("account_title").value != "" && window.document.getElementById("account_number").value != "" &&
        window.document.getElementById("account_user_name").value != "" && window.document.getElementById("account_clear_code").value != "")
    {
        if (NextButtonInCreateBankAccountClickPay) {
            window.document.getElementById("aj_dialog_new_order").style.display = "none";
            window.document.getElementById("aj_dialog_new_edit_bank_account").style.display = "none";
            window.document.getElementById("accept_commission_dialog").style.display = "block";

            // console.log("salam");

            NextButtonInCreateBankAccountClickPay = false;
            BankAccountFilled = true;
        } else {

            // console.log("salam2");

            try {
                // Collect data from form
                const formData = new FormData();

                if (InUpdateMode) {
                    formData.append('id', UpdateItemId);
                }

                // console.log("salam3");

                formData.append('account_title', document.getElementById('account_title').value.replaceAll(",", "").trim());
                formData.append('account_e_transfer', document.getElementById('account_number').value.replaceAll(",", "").trim());
                formData.append('account_shaba', document.getElementById('account_clear_code').value.replaceAll(",", "").trim());
                //formData.append('account_b', document.getElementById('currency_value').value.replaceAll(",", "").trim());

                // console.log("salam4");
                // console.log("salam "+NewBankAccountLocation);

                if (NewBankAccountLocation != "")
                {
                    if (NewBankAccountLocation == "IRR")
                    {
                        formData.append('account_location', "IR");
                        formData.append('account_b', document.getElementById('currency_propose_input').value.replaceAll(",", "").trim());
                    }
                    else if (NewBankAccountLocation == "CAD")
                    {
                        formData.append('account_location', "CA");
                        formData.append('account_b', document.getElementById('currency_value').value.replaceAll(",", "").trim());
                    }

                    formData.append('account_currency_type', NewBankAccountLocation);
                }
                else
                {
                    if (document.getElementById('account_currency_type').value == "CAD")
                    {
                        formData.append('account_location', "CA");
                        formData.append('account_b', document.getElementById('currency_propose_input').value.replaceAll(",", "").trim());
                    }
                    else if (document.getElementById('account_currency_type').value == "IRR")
                    {
                        formData.append('account_location', "IR");
                        formData.append('account_b', document.getElementById('currency_value').value.replaceAll(",", "").trim());
                    }
                }

                formData.append('aacount_user_name', document.getElementById('account_user_name').value.trim());
                formData.append('account_status', document.getElementById('account_status').value);
                // formData.append('account_currency_type', document.getElementById('account_currency_type').value);
                // formData.append('account_balace', document.getElementById('account_balance').value);

                // Validate form
                if (!validateForm(formData)) {
                    return;
                }

                // Show loading state
                // const originalText = saveButton.textContent;
                // saveButton = window.document.getElementById("exchange_bank_account_save_button");
                // saveButton.textContent = 'Saving...';
                // saveButton.disabled = true;

                // Send to API
                const response = await sendBankAccountDataToAPI(formData);

                // Restore button state
                // saveButton.textContent = originalText;
                // saveButton.disabled = false;

                if (response.status === '200') {
                    if (BankAccountFilled) {
                        NewBankAccountId = JSON.parse(response.data).id;
                        //console.log(NewBankAccountId);

                        return;
                    } else {
                        // Redirect with success message
                        const currentUrl = window.location.href.split('?')[0]; // Remove existing query params
                        const newUrl = `${currentUrl}?message=Operation is Successful.`;
                        window.location.href = newUrl;
                    }
                } else {
                    throw new Error(response.status_message || 'Failed to save account information,Check KYC');
                }

            } catch (error) {
                console.error('Error:', error);
                alert('Error: ' + (error.message || 'An error occurred while saving data'));

                // Restore button state on error
                saveButton.textContent = 'Save Bank Account';
                saveButton.disabled = false;
            }
        }
    }
    else
    {
        // alert("Please fill in the required fields carefully.");
    }
}


async function GetBankAccountDitalesDialog(e,id)
{
    try {
        var dialog_background_size = window.document.getElementById("dialog_background_size");
        dialog_background_size.style.display = "flex";

        // FIXED: Remove JSON.parse() since response.json() already parses the data
        const response = await ReadBankAccountDataToAPI(id);

        // Check if response has data property or is the data itself
        const accountData = response.data || response;

        // console.log("ok");
        // Fill the form with the data
        fillEditForm(JSON.parse(response.data));


        window.document.getElementById("exchange_bank_account_save_button").onclick = ChangeBankAccountDitalesEvent;


        var aj_dialog_new_edit_bank_account = window.document.getElementById("aj_dialog_new_edit_bank_account");
        aj_dialog_new_edit_bank_account.style.display = "block";

    } catch (error) {
        console.error('Error loading account details:', error);
        alert('Error loading account details: ' + error.message);
        close_dialog();
    }
}

// Function to fill edit form with data
function fillEditForm(accountData) {

    try {
        UpdateItemId = accountData.id;
        InUpdateMode = true;

        window.document.getElementById("account_user_name").value = accountData.account_user_name;
        window.document.getElementById("account_title").value = accountData.account_title;
        window.document.getElementById("account_number").value = accountData.e_transfer;
        window.document.getElementById("account_clear_code").value = accountData.shaba;
        window.document.getElementById("account_location").value = accountData.account_location;
        window.document.getElementById("account_status").value = accountData.account_status;
        window.document.getElementById("account_currency_type").value = accountData.account_currency_type;
        // window.document.getElementById("account_balance").value=accountData.account_balance;
    }
    catch (e) {
        console.log("Error "+e);
    }
}

// Validation function
function validateForm(data) {
    // const requiredFields = [
    //     { field: data.title, name: 'Account Title' },
    //     { field: data.number, name: 'Account Number' },
    //     { field: data.location, name: 'Account Location' },
    //     { field: data.userName, name: 'Account User Name' },
    //     { field: data.status, name: 'Account Status' },
    //     { field: data.currencyType, name: 'Currency Type' },
    //     //{ field: data.balance, name: 'Account Balance' }
    // ];
    //
    // // Check required fields
    // for (const field of requiredFields) {
    //     if (!field.field) {
    //         alert(`Please fill in the "${field.name}" field.`);
    //         return false;
    //     }
    // }
    //
    // // Validate account number (16 digits)
    // if (data.number && !/^\d{16}$/.test(data.number)) {
    //     alert('Account number must be 16 digits.');
    //     return false;
    // }
    //
    // // Validate balance (must be positive)
    // if (data.balance && parseFloat(data.balance) < 0) {
    //     alert('Account balance cannot be negative.');
    //     return false;
    // }

    return true;
}

// Optional: Form clearing function
function clearForm() {
    const inputs = document.querySelectorAll('.dialog_input');
    inputs.forEach(input => {
        if (input.tagName === 'SELECT') {
            input.selectedIndex = 0;
        } else {
            input.value = '';
        }
    });
}


function OnChangeBankAccount(e)
{
    var currency_account_name = window.document.getElementById("currency_account_name");
    if(currency_account_name.value == "AddNewBankAccount")
    {
        InUpdateMode=false;
    }
    else
    {
        InUpdateMode=true;
    }
}


// Function to send data to API
async function sendBankAccountDataToAPI(formData) {

    if(InUpdateMode==true) {
        const API_URL = '/api/v1/GetUpdateBankAccount';

        const response = await fetch(API_URL, {
            headers: {
                "auth": getAuthCookie('auth')
            },
            method: 'POST',
            body: formData
        });

        if (!response.ok) {
            const errorData = await response.json().catch(() => ({}));
            throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
        }

        return await response.json();
    }
    else
    {
        const API_URL = '/api/v1/GetAddNewBankAccount';

        const response = await fetch(API_URL, {
            headers: {
                "auth": getAuthCookie('auth')
            },
            method: 'POST',
            body: formData
        });

        if (!response.ok) {
            const errorData = await response.json().catch(() => ({}));
            throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
        }

        return await response.json();
    }

}


async function sendChangeBankAccountDitales(formData) {

    const API_URL = '/api/v1/GetUpdateBankAccountDitales';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'POST',
        body: formData
    });

    if (!response.ok) {
        const errorData = await response.json().catch(() => ({}));
        throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
    }

    return await response.json();

}


async function sendBankAccountDataToAPIBalance(e,id,balance) {

    const formData = new FormData();
    formData.append("id",id);
    if(window.document.getElementById("currency_account_name").innerText.includes("CA"))
    {
        formData.append("account_balace", window.document.getElementById("currency_value").value.replaceAll(",",""));
    }
    else
    {
        formData.append("account_balace", window.document.getElementById("currency_propose_input").value.replaceAll(",",""));
    }

    if(InUpdateMode==true) {
        const API_URL = '/api/v1/GetUpdateBankAccountBalance';

        const response = await fetch(API_URL, {
            headers: {
                "auth": getAuthCookie('auth')
            },
            method: 'POST',
            body: formData
        });

        if (!response.ok) {
            const errorData = await response.json().catch(() => ({}));
            throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
        }

        return await response.json();
    }
}

async function ReadBankAccountDataToAPI(id)
{
    const API_URL = '/api/v1/GetBankAccountData/' + id;

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'GET'
    });

    if (!response.ok) {
        const errorText = await response.text();
        throw new Error(`HTTP error! status: ${response.status}, response: ${errorText}`);
    }

    return await response.json();
}

// Validation function
function validateForm(formData) {
    // const requiredFields = [
    //     { field: formData.get('account_title'), name: 'Account Title' },
    //     { field: formData.get('account_number'), name: 'Account Number' },
    //     { field: formData.get('account_location'), name: 'Account Location' },
    //     { field: formData.get('aacount_user_name'), name: 'Account User Name' },
    //     { field: formData.get('account_status'), name: 'Account Status' },
    //     { field: formData.get('account_currency_type'), name: 'Currency Type' },
    //     // { field: formData.get('account_balace'), name: 'Account Balance' }
    // ];
    //
    // // Check required fields
    // for (const field of requiredFields) {
    //     if (!field.field) {
    //         alert(`Please fill in the "${field.name}" field.`);
    //         return false;
    //     }
    // }
    //
    // // Validate account number (16 digits)
    // const accountNumber = formData.get('account_number');
    // if (accountNumber && !/^\d{16}$/.test(accountNumber)) {
    //     alert('Account number must be 16 digits.');
    //     return false;
    // }
    //
    // // Validate balance (must be positive)
    // // const balance = parseFloat(formData.get('account_balace'));
    // // if (isNaN(balance) || balance < 0) {
    // //     alert('Account balance must be a positive number.');
    // //     return false;
    // // }

    return true;
}

// Optional: Check for success message on page load
function checkForSuccessMessage() {
    const urlParams = new URLSearchParams(window.location.search);
    const message = urlParams.get('message');

    if (message === 'operation is done') {
        alert('Operation completed successfully!');
        // Remove the message parameter from URL without reloading
        const cleanUrl = window.location.href.split('?')[0];
        window.history.replaceState({}, document.title, cleanUrl);
    }
}

/******************************Bank account end***************************/



/******************************Take currency start***************************/
var OrderHaveId="";
var OrderHaveValue="";
// async function OpenTakeCurrencyDialog(e,order_id,value)
// {
//     var dialog_background_size=window.document.getElementById("dialog_background_size");
//     dialog_background_size.style.display="flex";
//
//     //Get read bank accounts
//     var BankAccounts = await GetReadAllBankAccounts(this);
//     var BankAccountsData = JSON.parse(BankAccounts.data);
//     var currency_p_bank = window.document.getElementById("currency_p_bank");
//
//     for(var i=0;i<BankAccountsData.length;i++)
//     {
//         currency_p_bank.innerHTML+="<option value='"+BankAccountsData[i].id+"'>"+BankAccountsData[i].account_title+"</option>";
//     }
//
//     var aj_dialog_take=window.document.getElementById("aj_dialog_take");
//     aj_dialog_take.style.display="block";
//
//     OrderHaveId=order_id;
//     OrderHaveValue=value;
// }

var MachingOrderId="0";
var TakeBBLANCE="";
async function OpenTakeCurrencyDialog(e,order_id,value,opration,most_cad,most_irr)
{
    MachingOrderId=order_id;

    NextButtonInCreateBankAccountClickPay=true;
    NextButtonInCreateBankAccountClickPayTakeOrder=true;
    GetOnClickOnSubmitNewOrderr=true;

    window.document.getElementById("dialog_background_size").style.display="flex";
    window.document.getElementById("aj_dialog_new_order").style.display = "none";
    window.document.getElementById("aj_dialog_new_edit_bank_account").style.display = "block";
    window.document.getElementById("exchange_bank_account_save_button").innerText = "Next";

    //Get Commissions
    var CommissionsApi=await GetReadAllCommissions(this);
    var CommissionsData = JSON.parse(CommissionsApi.data);


    //Get Bank accounts
    IRBank=CommissionsData.iran_bank;
    CABank=CommissionsData.canada_bank;

    var BankAccountAddress=window.document.getElementById("BankAccountAddress");

    if(opration == "Sell") {

        window.document.getElementById("account_number").disabled = false;
        window.document.getElementById("account_clear_code").disabled = true;
        window.document.getElementById("account_currency_type").value="CAD";
        window.document.getElementById("account_clear_code").value="-";

        document.getElementById('currency_propose_input').value = most_irr;
        document.getElementById('currency_value').value = most_cad;

        window.document.getElementById("NewOrderDialogCommissionBottomFinalPAY").innerText="Pay Now : "+formatNumberWithCommas(most_irr)+" IRR";

        NewBankAccountLocation = "CAD";

        BankAccountAddress.innerText = "Iran Account \n"+IRBank;
    }
    else if(opration == "Buy")
    {
        window.document.getElementById("account_number").disabled = true;
        window.document.getElementById("account_clear_code").disabled = false;
        window.document.getElementById("account_currency_type").value="IRR";
        window.document.getElementById("account_number").value="-";

        document.getElementById('currency_propose_input').value = most_cad;
        document.getElementById('currency_value').value = most_irr;

        window.document.getElementById("NewOrderDialogCommissionBottomFinalPAY").innerText="Pay Now : "+formatNumberWithCommas(most_cad)+" CAD";

        NewBankAccountLocation = "IRR";

        BankAccountAddress.innerText = "Canada Account \n"+CABank;
    }


}

async function GetOnClickTakeCurrencyValue(e)
{
    var aj_dialog_take=window.document.getElementById("aj_dialog_take");
    aj_dialog_take.style.display="none";

    var currency_p_value = parseInt(window.document.getElementById("currency_p_value").value);
    var currency_p_bank = parseInt(window.document.getElementById("currency_p_bank").value);

    if(OrderHaveId == 0)
    {
        window.top.location.href="/User/Panel/Logout";
    }

    if(currency_p_bank==0)
    {
        window.top.location.href="/User/Panel/ExchangeOrders?message=The ID number is not valid.";
    }

    if(currency_p_value > parseInt(OrderHaveValue))
    {
        window.top.location.href="/User/Panel/ExchangeOrders?message=The input value is greater than the allowed limit.";
    }

    const formData = new FormData();
    formData.append('order_id', OrderHaveId+"");
    formData.append('take_value', currency_p_value+"");
    formData.append('account_id', currency_p_bank+"");

    const response = await SendTakeDitalesApi(formData);

    if (response.status === '200') {
        // Redirect with success message
        const currentUrl = window.location.href.split('?')[0]; // Remove existing query params
        const newUrl = `${currentUrl}?message=Operation is Successful.`;
        window.location.href = newUrl;
    }
    else
    {
        window.location.href = "/User/Panel/ExchangeOrders?message=Please Try Again a Few Moment later";
        throw new Error(response.status_message || 'Failed to save account information,Check KYC');
    }

}

async function SendTakeDitalesApi(formData) {

    const API_URL = '/api/v1/GetTakeOrder';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'POST',
        body: formData
    });

    if (!response.ok) {
        const errorData = await response.json().catch(() => ({}));
        throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
    }

    return await response.json();

}


async function SendTakeDitalesApiByReceipt(formData) {

    const API_URL = '/api/v1/GetTakeOrderByReceipt';

    const response = await fetch(API_URL, {
        headers: {
            "auth": getAuthCookie('auth')
        },
        method: 'POST',
        body: formData
    });

    if (!response.ok) {
        const errorData = await response.json().catch(() => ({}));
        throw new Error(errorData.status_message || `HTTP error! status: ${response.status}`);
    }

    return await response.json();

}
/******************************Take currency end***************************/












































function convertCurrency(amount, fromCurrency, toCurrency, cadToIrrRate = 74500) {
    // Input validation
    if (typeof amount !== 'number' || amount < 0) {
        throw new Error('Amount must be a positive number');
    }

    if (typeof cadToIrrRate !== 'number' || cadToIrrRate <= 0) {
        throw new Error('CAD exchange rate must be a positive number');
    }

    if (!['CAD', 'IRR'].includes(fromCurrency) || !['CAD', 'IRR'].includes(toCurrency)) {
        throw new Error('Only CAD and IRR currencies are supported');
    }

    // If same currency, return same amount
    if (fromCurrency === toCurrency) {
        return amount;
    }

    // Convert CAD to IRR
    if (fromCurrency === 'CAD' && toCurrency === 'IRR') {
        return Math.round(amount * cadToIrrRate);
    }

    // Convert IRR to CAD
    if (fromCurrency === 'IRR' && toCurrency === 'CAD') {
        return Number((amount / cadToIrrRate).toFixed(8));
    }
}

// Helper functions
function cadToIrr(cadAmount, exchangeRate = 74500) {
    return convertCurrency(cadAmount, 'CAD', 'IRR', exchangeRate);
}

function irrToCad(irrAmount, exchangeRate = 74500) {
    return convertCurrency(irrAmount, 'IRR', 'CAD', exchangeRate);
}

function formatNumberWithCommas(number) {
    const numStr = String(Math.round(number)).replace(/[^0-9]/g, '');
    return numStr.replace(/\B(?=(\d{3})+(?!\d))/g, ',');
}
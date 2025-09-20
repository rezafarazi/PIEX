// Format Canadian Dollar (CAD) - Standard format: 1,000.00
function formatCAD(value) {
    if (!value) return '';

    // Remove all non-numeric characters except decimal point
    let numStr = value.replace(/[^\d.]/g, '');

    // Prevent multiple decimal points
    let parts = numStr.split('.');
    if (parts.length > 2) {
        numStr = parts[0] + '.' + parts.slice(1).join('');
    }

    // Split into integer and decimal parts
    parts = numStr.split('.');
    let integerPart = parts[0] || '';
    let decimalPart = parts[1] || '';

    // Limit decimal to 2 digits
    if (decimalPart.length > 2) {
        decimalPart = decimalPart.substring(0, 2);
    }

    // Format integer part with commas
    if (integerPart && integerPart !== '0') {
        let num = parseInt(integerPart);
        integerPart = num.toLocaleString('en-US');
    }

    // Combine parts
    let result = integerPart || '0';
    if (parts.length > 1) {
        result += '.' + decimalPart;
    }

    return result;
}

// Format Iranian Rial (IRR) - Format: 790,000,000
function formatIRR(value) {
    // Remove all non-numeric characters
    let numStr = value.replace(/[^\d]/g, '');

    // Format with commas as thousands separator
    if (numStr) {
        return parseInt(numStr).toLocaleString('en-US');
    }

    return '';
}

// Get clean numeric value from formatted input
function getNumericValue(value, currency) {
    if (currency === 'CAD') {
        // Remove commas and convert to float
        return parseFloat(value.replace(/,/g, '')) || 0;
    } else if (currency === 'IRR') {
        return parseInt(value.replace(/[^\d]/g, '')) || 0;
    }
    return 0;
}

// Apply event listeners to inputs
document.addEventListener('DOMContentLoaded', function() {
    // Canadian Dollar inputs
    const cadInputs = document.querySelectorAll('.currency-cad, input[data-currency="CAD"]');
    cadInputs.forEach(input => {
        // Change to text input to support formatting
        input.type = 'text';

        input.addEventListener('input', function(e) {
            let newValue = formatCAD(e.target.value);
            e.target.value = newValue;
        });

        // Format initial value if exists
        if (input.value) {
            input.value = formatCAD(input.value);
        }
    });

    // Iranian Rial inputs
    const irrInputs = document.querySelectorAll('.currency-irr, input[data-currency="IRR"]');
    irrInputs.forEach(input => {
        // Change to text input to support formatting
        input.type = 'text';

        input.addEventListener('input', function(e) {
            let newValue = formatIRR(e.target.value);
            e.target.value = newValue;
        });

        // Format initial value if exists
        if (input.value) {
            input.value = formatIRR(input.value);
        }
    });
});

// Apply formatting to existing inputs in your original code
function applyCurrencyFormatting() {
    // Currency value input in new order form
    const currencyValueInput = document.getElementById('currency_value');
    if (currencyValueInput) {
        currencyValueInput.setAttribute('data-currency', 'CAD');
        currencyValueInput.classList.add('currency-cad');

        currencyValueInput.addEventListener('input', function(e) {
            let cursorPosition = e.target.selectionStart;
            let oldValue = e.target.value;
            let newValue = formatCAD(oldValue);

            e.target.value = newValue;

            let diff = newValue.length - oldValue.length;
            e.target.setSelectionRange(cursorPosition + diff, cursorPosition + diff);
        });
    }

    // Iranian Rial value input in new order form
    const currencyProposeInput = document.getElementById('currency_propose_input');
    if (currencyProposeInput) {
        currencyProposeInput.setAttribute('data-currency', 'IRR');
        currencyProposeInput.classList.add('currency-irr');

        currencyProposeInput.addEventListener('input', function(e) {
            let cursorPosition = e.target.selectionStart;
            let oldValue = e.target.value;
            let newValue = formatIRR(oldValue);

            e.target.value = newValue;

            let diff = newValue.length - oldValue.length;
            e.target.setSelectionRange(cursorPosition + diff, cursorPosition + diff);
        });
    }

    // Currency value input in Take Currency form
    const currencyPValueInput = document.getElementById('currency_p_value');
    if (currencyPValueInput) {
        currencyPValueInput.setAttribute('data-currency', 'CAD');
        currencyPValueInput.classList.add('currency-cad');

        currencyPValueInput.addEventListener('input', function(e) {
            let cursorPosition = e.target.selectionStart;
            let oldValue = e.target.value;
            let newValue = formatCAD(oldValue);

            e.target.value = newValue;

            let diff = newValue.length - oldValue.length;
            e.target.setSelectionRange(cursorPosition + diff, cursorPosition + diff);
        });
    }
}

// Apply formatting after page load
document.addEventListener('DOMContentLoaded', applyCurrencyFormatting);

// Helper function to get numeric value for calculations
function getCurrencyNumericValue(inputId) {
    const input = document.getElementById(inputId);
    if (!input) return 0;

    const currency = input.getAttribute('data-currency');
    return getNumericValue(input.value, currency);
}
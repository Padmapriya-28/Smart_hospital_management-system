function confirmDelete(message) {
    return window.confirm(message || 'Are you sure you want to delete this record?');
}

function calculateBillTotal() {
    const consultationFee = parseFloat(document.getElementById('consultationFee')?.value || '0');
    const medicineCharge = parseFloat(document.getElementById('medicineCharge')?.value || '0');
    const labCharge = parseFloat(document.getElementById('labCharge')?.value || '0');
    const total = consultationFee + medicineCharge + labCharge;
    const totalField = document.getElementById('totalAmount');
    if (totalField) {
        totalField.value = total.toFixed(2);
    }
}

document.addEventListener('DOMContentLoaded', function () {
    calculateBillTotal();
});

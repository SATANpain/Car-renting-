document.addEventListener('DOMContentLoaded', function() {
    const rentForm = document.getElementById('rentForm');
    const returnForm = document.getElementById('returnForm');

    if (rentForm) {
        rentForm.addEventListener('submit', function(e) {
            e.preventDefault();

            const customerName = document.getElementById('customerName').value;
            const carId = document.getElementById('carSelect').value;
            const days = document.getElementById('days').value;

            fetch('/rent', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded',
                },
                body: `customerName=${encodeURIComponent(customerName)}&carId=${encodeURIComponent(carId)}&days=${encodeURIComponent(days)}`
            })
                .then(response => response.text())
                .then(message => {
                    alert(message);
                    if (message.toLowerCase().includes('success')) {
                        window.location.reload();
                    }
                })
                .catch(error => {
                    console.error('Error:', error);
                    alert('An error occurred while processing your request.');
                });
        });
    }

    if (returnForm) {
        returnForm.addEventListener('submit', function(e) {
            e.preventDefault();

            const carId = document.getElementById('returnCarId').value;

            fetch('/return', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded',
                },
                body: `carId=${encodeURIComponent(carId)}`
            })
                .then(response => response.text())
                .then(message => {
                    alert(message);
                    if (message.toLowerCase().includes('success')) {
                        window.location.reload();
                    }
                })
                .catch(error => {
                    console.error('Error:', error);
                    alert('An error occurred while processing your request.');
                });
        });
    }
});

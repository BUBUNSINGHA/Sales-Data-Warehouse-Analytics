<html>
<head>

<title>Sales Dashboard</title>

<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

</head>

<body>

<h1>Sales Analytics Dashboard</h1>

<canvas id="salesChart"></canvas>

<script>

const ctx = document.getElementById('salesChart');

new Chart(ctx, {
    type: 'bar',
    data: {
        labels: ['Laptop','Mobile','Shoes','Watch','Headphones'],
        datasets: [{
            label: 'Sales Revenue',
            data: [80000,50000,3000,7000,6000]
        }]
    }
});

</script>

</body>
</html>
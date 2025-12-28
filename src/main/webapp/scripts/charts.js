// Pie chart
const ctx = document.getElementById('chart-one').getContext('2d');
const exercises = ['Running', 'Cycling', 'Walking', 'Gym Workout'];
const values = [7, 3, 11, 6];
const pieColor = ["red", "green", "blue", "orange"];

new Chart(ctx, {
  type: "pie",
  data: {
    labels: exercises,
    datasets: [{
      backgroundColor: pieColor,
      data: values
    }]
  },
  options: {
    title: {
      display: true,
      text: "Monthly Exercises"
    }
  }
});

// Bar chart
const ctx2 = document.getElementById('chart-two').getContext('2d');
const days = ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday'];
const calories = [1800, 1900, 2100, 1500, 1700, 1850, 2050];
const barColor = ["red", "orange","yellow","green", "blue", "pink", "purple"];
new Chart(ctx2, {
  type: 'bar',
  data: {
    labels: days,
    datasets: [{
      label: 'Daily Calories',
      data: calories,
      backgroundColor: barColor
    }]
  },
  options: {
    responsive: true,
    scales: {
      yAxes: [{
        ticks: { beginAtZero: true }
      }]
    }
  }
});
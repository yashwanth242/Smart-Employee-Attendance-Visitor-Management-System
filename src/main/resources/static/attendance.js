const API_URL = "http://localhost:8080/attendance";

async function loadAttendance() {
    const response = await fetch(API_URL);
    const data = await response.json();

    let table = document.getElementById("attendanceTableBody");
    table.innerHTML = "";

    data.forEach(attendance => {
        table.innerHTML += `
            <tr>
                <td>${attendance.id}</td>
                <td>${attendance.employeeId}</td>
                <td>${attendance.attendanceDate}</td>
                <td>${attendance.status}</td>
            </tr>
        `;
    });
}

async function addAttendance() {

    const employeeId = document.getElementById("employeeId").value;
    const attendanceDate = document.getElementById("attendanceDate").value;
    const status = document.getElementById("status").value;

    const attendance = {
        employeeId: employeeId,
        attendanceDate: attendanceDate,
        status: status
    };

    await fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(attendance)
    });

    loadAttendance();
}

window.onload = loadAttendance;
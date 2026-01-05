// Concepts Covered:
// DOM Manipulation, Events, ES6, Dynamic Rendering

const form = document.getElementById("studentForm");
const tableBody = document.getElementById("tableBody");
const errorBox = document.getElementById("error");
const searchBox = document.getElementById("search");

form.addEventListener("submit", e => {
    e.preventDefault();

    const nameVal = document.getElementById("name").value;
    const emailVal = document.getElementById("email").value;
    const ageVal = Number(document.getElementById("age").value);
    const deptVal = document.getElementById("dept").value;

    const error = validateForm(nameVal, emailVal, ageVal, deptVal);
    if (error) {
        errorBox.textContent = error;
        return;
    }

    errorBox.textContent = "";

    const student = {
        id: Date.now(),
        name: nameVal,
        email: emailVal,
        age: ageVal,
        dept: deptVal
    };

    saveStudent(student);
    render();
    form.reset();
});

searchBox.addEventListener("input", render);

function render() {
    const keyword = searchBox.value.toLowerCase();
    const students = getStudents().filter(s =>
        s.name.toLowerCase().includes(keyword)
    );

    tableBody.innerHTML = "";

    students.forEach(s => {
        tableBody.innerHTML += `
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.dept}</td>
                <td>${s.email}</td>
                <td>
                    <button class="delete" onclick="removeStudent(${s.id})">Delete</button>
                </td>
            </tr>
        `;
    });
}

function removeStudent(id) {
    deleteStudent(id);
    render();
}

render();

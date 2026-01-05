// Concepts Covered:
// LocalStorage, JSON, CRUD Operations

function getStudents() {
    return JSON.parse(localStorage.getItem("students")) || [];
}

function saveStudent(student) {
    const students = getStudents();
    students.push(student);
    localStorage.setItem("students", JSON.stringify(students));
}

function deleteStudent(id) {
    let students = getStudents();
    students = students.filter(s => s.id !== id);
    localStorage.setItem("students", JSON.stringify(students));
}

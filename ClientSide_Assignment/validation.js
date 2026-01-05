// Concepts Covered:
// Regex, Functions, Conditional Logic

function validateForm(name, email, age, dept) {

    const nameRegex = /^[A-Za-z ]{3,}$/;
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!nameRegex.test(name))
        return "Invalid name (min 3 letters)";

    if (!emailRegex.test(email))
        return "Invalid email format";

    if (age < 18 || age > 60)
        return "Age must be between 18 and 60";

    if (!dept)
        return "Select department";

    return null;
}

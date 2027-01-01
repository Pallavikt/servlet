<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Robot Wars Entry</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white text-center">
                    <h3>Robot Wars Entry</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");
                        String error = (String) request.getAttribute("error");

                        if (error != null) {
                    %>

                    <div class="alert alert-danger text-center">
                        <%= error %>
                    </div>

                    <%
                        } else if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Robot Registered Successfully!</h5>
                        <p class="mb-0">Your robot has been added to the competition.</p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Registration Failed!</h5>
                        <p class="mb-0">Please try again.</p>
                    </div>

                    <%
                            }
                    %>

                    <div class="d-grid gap-2">

                        <a href="${pageContext.request.contextPath}/index.jsp"
                           class="btn btn-primary">
                            Back to Home
                        </a>

                        <a href="${pageContext.request.contextPath}/robot-wars.jsp"
                           class="btn btn-outline-secondary">
                            Register Another Robot
                        </a>

                    </div>

                    <%
                        } else {
                    %>

                    <form action="robot" method="post">

                        <div class="mb-3">
                            <label for="botName" class="form-label">
                                Bot Name:
                            </label>

                            <input type="text" class="form-control"
                                   id="botName" name="botName" required>
                        </div>

                        <div class="mb-3">
                            <label for="builderTeam" class="form-label">
                                Builder Team:
                            </label>

                            <input type="text" class="form-control"
                                   id="builderTeam" name="builderTeam" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Weight Class:</label>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="featherweight" name="weightClass"
                                       value="Featherweight" required>

                                <label for="featherweight" class="form-check-label">
                                    Featherweight
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="middleweight" name="weightClass"
                                       value="Middleweight">

                                <label for="middleweight" class="form-check-label">
                                    Middleweight
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="heavyweight" name="weightClass"
                                       value="Heavyweight">

                                <label for="heavyweight" class="form-check-label">
                                    Heavyweight
                                </label>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="primaryWeapon" class="form-label">
                                Primary Weapon:
                            </label>

                            <select class="form-select" id="primaryWeapon"
                                    name="primaryWeapon" required>
                                <option value="">Select Weapon</option>
                                <option value="Spinner">Spinner</option>
                                <option value="Flipper">Flipper</option>
                                <option value="Flame">Flame</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="entryFeePaid" class="form-label">
                                Entry Fee Paid:
                            </label>

                            <input type="number" class="form-control"
                                   id="entryFeePaid" name="entryFeePaid"
                                   min="0.01" step="0.01" required>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Register Robot">
                        </div>

                    </form>

                    <%
                        }
                    %>

                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>
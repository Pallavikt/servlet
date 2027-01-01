<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Paranormal Investigation Log</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white text-center">
                    <h3>Paranormal Investigation Log</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Investigation Saved Successfully!</h5>
                        <p class="mb-0">Your paranormal activity has been recorded.</p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Save Investigation!</h5>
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

                        <a href="${pageContext.request.contextPath}/ghost-log.jsp"
                           class="btn btn-outline-secondary">
                            Add Another Investigation
                        </a>

                    </div>

                    <%
                        } else {
                    %>

                    <form action="ghost" method="post">

                        <div class="mb-3">
                            <label for="locationName" class="form-label">
                                Location Name:
                            </label>

                            <input type="text" class="form-control"
                                   id="locationName" name="locationName" required>
                        </div>

                        <div class="mb-3">
                            <label for="emfReading" class="form-label">
                                EMF Reading:
                            </label>

                            <input type="number" class="form-control"
                                   id="emfReading" name="emfReading"
                                   step="0.01" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Cold Spot Detected:</label>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="coldYes" name="coldSpotDetected"
                                       value="Yes" required>

                                <label for="coldYes" class="form-check-label">
                                    Yes
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="radio" class="form-check-input"
                                       id="coldNo" name="coldSpotDetected"
                                       value="No">

                                <label for="coldNo" class="form-check-label">
                                    No
                                </label>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Activity Types:</label>

                            <div class="form-check">
                                <input type="checkbox" class="form-check-input"
                                       id="footsteps" name="activityTypes"
                                       value="Footsteps">

                                <label for="footsteps" class="form-check-label">
                                    Footsteps
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="checkbox" class="form-check-input"
                                       id="whispering" name="activityTypes"
                                       value="Whispering">

                                <label for="whispering" class="form-check-label">
                                    Whispering
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="checkbox" class="form-check-input"
                                       id="shadow" name="activityTypes"
                                       value="Shadow Figure">

                                <label for="shadow" class="form-check-label">
                                    Shadow Figure
                                </label>
                            </div>

                            <div class="form-check">
                                <input type="checkbox" class="form-check-input"
                                       id="movingObjects" name="activityTypes"
                                       value="Moving Objects">

                                <label for="movingObjects" class="form-check-label">
                                    Moving Objects
                                </label>
                            </div>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Submit Investigation">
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
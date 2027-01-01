<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Escape Room Team Record</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h3>Escape Room Team Record</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Record Submitted Successfully!</h5>
                        <p class="mb-0">
                            Your final score is:
                            <strong><%= request.getAttribute("finalScore") %></strong>
                        </p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Submit Record!</h5>
                        <p class="mb-0">Please try again.</p>
                    </div>

                    <%
                            }
                    %>

                    <div class="d-grid gap-2">
                        <a href="${pageContext.request.contextPath}/index.jsp"
                           class="btn btn-primary">Back to Home</a>

                        <a href="${pageContext.request.contextPath}/escape-room.jsp"
                           class="btn btn-outline-secondary">Submit Another Record</a>
                    </div>

                    <%
                        } else {
                    %>

                    <form action="escape" method="post">

                        <div class="mb-3">
                            <label for="teamName" class="form-label">Team Name:</label>
                            <input type="text" class="form-control"
                                   id="teamName" name="teamName" required>
                        </div>

                        <div class="mb-3">
                            <label for="roomTheme" class="form-label">Room Theme:</label>
                            <select class="form-select" id="roomTheme"
                                    name="roomTheme" required>
                                <option value="">Select Room Theme</option>
                                <option value="Pharaoh's Tomb">Pharaoh's Tomb</option>
                                <option value="Submarine Leak">Submarine Leak</option>
                                <option value="Prison Break">Prison Break</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="completionMinutes" class="form-label">
                                Completion Time (Minutes):
                            </label>
                            <input type="number" class="form-control"
                                   id="completionMinutes" name="completionMinutes"
                                   min="1" required>
                        </div>

                        <div class="mb-3">
                            <label for="hintsUsed" class="form-label">Hints Used:</label>
                            <input type="number" class="form-control"
                                   id="hintsUsed" name="hintsUsed"
                                   min="0" required>
                        </div>

                        <div class="form-check mb-3">
                            <input type="checkbox" class="form-check-input"
                                   id="escapedInTime" name="escapedInTime"
                                   value="true">
                            <label for="escapedInTime" class="form-check-label">
                                Escaped in Time
                            </label>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Submit Record">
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
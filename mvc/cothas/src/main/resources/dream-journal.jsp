<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Dream Journal</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white text-center">
                    <h3>Dream Journal & Nightmare Decoder</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Dream Saved Successfully!</h5>
                        <p class="mb-0">Your dream has been added to the journal.</p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Save Dream!</h5>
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

                        <a href="${pageContext.request.contextPath}/dream-journal.jsp"
                           class="btn btn-outline-secondary">
                            Add Another Dream
                        </a>

                    </div>

                    <%
                        } else {
                    %>

                    <form action="dream" method="post">

                        <div class="mb-3">
                            <label for="dreamerName" class="form-label">
                                Dreamer Name:
                            </label>

                            <input type="text" class="form-control"
                                   id="dreamerName" name="dreamerName">
                        </div>

                        <div class="mb-3">
                            <label for="dreamDate" class="form-label">
                                Dream Date:
                            </label>

                            <input type="date" class="form-control"
                                   id="dreamDate" name="dreamDate" required>
                        </div>

                        <div class="mb-3">
                            <label for="lucidityLevel" class="form-label">
                                Lucidity Level (1–10):
                            </label>

                            <input type="number" class="form-control"
                                   id="lucidityLevel" name="lucidityLevel"
                                   min="1" max="10" required>
                        </div>

                        <div class="form-check mb-3">
                            <input type="checkbox" class="form-check-input"
                                   id="recurringDream" name="recurringDream"
                                   value="true">

                            <label for="recurringDream" class="form-check-label">
                                Recurring Dream
                            </label>
                        </div>

                        <div class="mb-3">
                            <label for="dreamPlot" class="form-label">
                                Dream Plot:
                            </label>

                            <textarea class="form-control"
                                      id="dreamPlot" name="dreamPlot"
                                      rows="4" required></textarea>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Save Dream">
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
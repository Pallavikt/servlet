<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Time Capsule Message</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">

                <div class="card-header bg-primary text-white text-center">
                    <h3>Time Capsule Message Vault</h3>
                </div>

                <div class="card-body">

                    <%
                        Boolean saved = (Boolean) request.getAttribute("saved");

                        if (saved != null) {
                            if (saved) {
                    %>

                    <div class="alert alert-success text-center">
                        <h5 class="mb-1">Message Saved Successfully!</h5>
                        <p class="mb-0">
                            Your time capsule has been created.
                        </p>
                    </div>

                    <%
                            } else {
                    %>

                    <div class="alert alert-danger text-center">
                        <h5 class="mb-1">Failed to Save Message!</h5>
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

                        <a href="${pageContext.request.contextPath}/time-capsule.jsp"
                           class="btn btn-outline-secondary">
                            Create Another Capsule
                        </a>

                    </div>

                    <%
                        } else {
                    %>

                    <form action="capsule" method="post">

                        <div class="mb-3">
                            <label for="senderName" class="form-label">
                                Sender Name:
                            </label>

                            <input type="text" class="form-control"
                                   id="senderName" name="senderName" required>
                        </div>

                        <div class="mb-3">
                            <label for="recipientEmail" class="form-label">
                                Recipient Email:
                            </label>

                            <input type="email" class="form-control"
                                   id="recipientEmail" name="recipientEmail" required>
                        </div>

                        <div class="mb-3">
                            <label for="secretMessage" class="form-label">
                                Secret Message:
                            </label>

                            <textarea class="form-control"
                                      id="secretMessage" name="secretMessage"
                                      rows="4" required></textarea>
                        </div>

                        <div class="mb-3">
                            <label for="unlockDate" class="form-label">
                                Unlock Date:
                            </label>

                            <input type="date" class="form-control"
                                   id="unlockDate" name="unlockDate" required>
                        </div>

                        <div class="d-grid">
                            <input type="submit" class="btn btn-primary"
                                   value="Save Time Capsule">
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
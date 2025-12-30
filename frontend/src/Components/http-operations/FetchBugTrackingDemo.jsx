import React, { useState, useEffect } from "react";

const FetchBugTrackingDemo = () => {
  const [applications, setApplications] = useState([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchApplications();
  }, []);

  const fetchApplications = () => {
    setIsLoading(true);
    fetch("http://localhost:8090/api/v1/applications")
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch application data");
        }
        return response.json();
      })
      .then((data) => {
        setApplications(data);
        setIsLoading(false);
        setError(null);
      })
      .catch((error) => {
        setError(error.message);
        setIsLoading(false);
      });
  };

  return (
    <div className="container mt-5 content-wrapper">
      <h2 className="text-center mb-4">Fetch API for Bug Tracking Demo</h2>
      {isLoading && <p className="text-center">Loading...</p>}
      {error && <p className="text-danger mt-3">{error}</p>}
      <div className="mt-4">
        <h3>Applications</h3>
        <table className="table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Created On</th>
              <th>Description</th>
              <th>Owner</th>
            </tr>
          </thead>
          <tbody>
            {applications.map((app) => (
              <tr key={app.id}>
                <td>{app.id}</td>
                <td>{app.name}</td>
                <td>{app.createdOn}</td>
                <td>{app.description}</td>
                <td>{app.owner}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Component Description */}
      <div className="mt-5">
        <h3>Component Description</h3>
        <p>
          This component demonstrates fetching data from a bug tracking API and
          displaying it in a table format. It utilizes React's state and effect
          hooks to manage the API request lifecycle.
        </p>
      </div>

      {/* Back to Topics Link */}
      <div className="mt-5">
        <a href="/topics" className="btn btn-secondary">
          Back to Topics
        </a>
      </div>
    </div>
  );
};

export default FetchBugTrackingDemo;

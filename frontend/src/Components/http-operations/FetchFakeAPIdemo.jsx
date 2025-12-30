import React, { useState } from "react";

const FetchFakeAPIdemo = () => {
  const [userData, setUserData] = useState([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState(null);

  const fetchUserData = () => {
    setIsLoading(true);
    fetch("https://jsonplaceholder.typicode.com/users")
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch user data");
        }
        return response.json();
      })
      .then((data) => {
        setUserData(data);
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
      <h2 className="text-center mb-4">Fetch Fake API Demo</h2>
      <div className="text-center">
        <button
          className="btn btn-primary"
          onClick={fetchUserData}
          disabled={isLoading}
        >
          {isLoading ? "Loading..." : "Fetch User Data"}
        </button>
      </div>
      {error && <p className="text-danger mt-3">{error}</p>}
      {userData.length > 0 && (
        <div className="mt-4">
          <h3>User Data</h3>
          <table className="table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Username</th>
                <th>Email</th>
                <th>Street</th>
                <th>Suite</th>
                <th>City</th>
                <th>Zipcode</th>
                <th>Phone</th>
                <th>Website</th>
                <th>Company Name</th>
                <th>Catch Phrase</th>
                <th>BS</th>
              </tr>
            </thead>
            <tbody>
              {userData.map((user) => (
                <tr key={user.id}>
                  <td>{user.id}</td>
                  <td>{user.name}</td>
                  <td>{user.username}</td>
                  <td>{user.email}</td>
                  <td>{user.address.street}</td>
                  <td>{user.address.suite}</td>
                  <td>{user.address.city}</td>
                  <td>{user.address.zipcode}</td>
                  <td>{user.phone}</td>
                  <td>{user.website}</td>
                  <td>{user.company.name}</td>
                  <td>{user.company.catchPhrase}</td>
                  <td>{user.company.bs}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
      <div className="text-center mt-4">
        <a href="/topics" className="btn btn-secondary">
          Back to Topics
        </a>
      </div>
    </div>
  );
};

export default FetchFakeAPIdemo;

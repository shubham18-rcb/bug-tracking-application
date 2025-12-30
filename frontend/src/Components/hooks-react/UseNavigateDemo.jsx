// UseNavigateDemo.jsx
import React from "react";
import { useNavigate } from "react-router-dom";

const UseNavigateDemo = () => {
  const navigate = useNavigate(); // hook for programmatic navigation

  const goToTopics = () => {
    navigate("/form-handling"); // redirect to /topics
  };

  return (
    <div>
      <h2>React Get Started</h2>
      <p>This page introduces how to get started with React.</p>

      <button onClick={goToTopics} className="btn btn-primary mt-3">
        Go to Topics
      </button>
    </div>
  );
};

export default UseNavigateDemo;

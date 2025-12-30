import React from "react";
import { Link } from "react-router-dom";

const HTTPRequestLibrariesDemo = () => {
  return (
    <div className="container mt-5 content-wrapper">
      <h2 className="text-center mb-4">HTTP Request Libraries Introduction</h2>

      {/* Fetch Section */}
      <div className="row">
        <div className="col-md-8 offset-md-2">
          <h3 className="mb-3">Fetch</h3>
          <p>
            <strong>Fetch</strong> is a built-in web API in modern browsers that
            allows you to make HTTP requests.
          </p>
          <p>
            It provides a simple and powerful interface for fetching resources
            asynchronously across the network.
          </p>
          <p>
            Fetch uses Promises, making it easy to work with asynchronous code
            and handle responses.
          </p>
          <p>
            Real-time use case: Fetch can be used in web applications to fetch
            data from RESTful APIs, such as fetching user data, posts, or
            products from a server.
          </p>
          <p>
            Advantages: Built-in browser support, simple and easy-to-use API,
            supports streaming responses.
          </p>
          <p>
            Disadvantages: Lack of support for older browsers, less feature-rich
            compared to Axios.
          </p>
        </div>
      </div>

      {/* Axios Section */}
      <div className="row mt-5">
        <div className="col-md-8 offset-md-2">
          <h3 className="mb-3">Axios</h3>
          <p>
            <strong>Axios</strong> is a popular JavaScript library for making
            HTTP requests in both browsers and Node.js environments.
          </p>
          <p>
            It provides a more feature-rich and flexible API compared to Fetch,
            with additional functionality such as request and response
            interception, built-in support for JSON parsing, and automatic
            transformation of request and response data.
          </p>
          <p>
            Axios also supports cancellation of requests and global
            request/response interceptors.
          </p>
          <p>
            Real-time use case: Axios is commonly used in larger web
            applications where more advanced HTTP request handling and error
            management are required. It is often preferred for its ease of use
            and robust feature set.
          </p>
          <p>
            Advantages: Comprehensive feature set, easy-to-use API, support for
            older browsers, request cancellation, and interceptors.
          </p>
          <p>
            Disadvantages: Adds additional bundle size to your application,
            requires installation as a dependency.
          </p>
        </div>
      </div>

      {/* Direct API Calls vs. Fetch/Axios Section */}
      <div className="row mt-5">
        <div className="col-md-8 offset-md-2">
          <h3 className="mb-3">Direct API Calls vs. Fetch/Axios</h3>
          <p>
            While it is possible to make API calls directly using browser APIs
            like Fetch or using Axios, using these libraries provides several
            advantages:
          </p>
          <ul>
            <li>Simplified syntax</li>
            <li>Better error handling</li>
            <li>Cross-browser compatibility</li>
            <li>Additional features</li>
          </ul>
          <p>
            In summary, both Fetch and Axios are powerful tools for making HTTP
            requests in web applications, each with its own set of advantages
            and use cases.
          </p>
        </div>
      </div>

      {/* Back to Topics Link */}
      <div className="row mt-5">
        <div className="col-md-8 offset-md-2">
          <Link to="/topics" className="btn btn-secondary">
            Back to Topics
          </Link>
        </div>
      </div>
    </div>
  );
};

export default HTTPRequestLibrariesDemo;

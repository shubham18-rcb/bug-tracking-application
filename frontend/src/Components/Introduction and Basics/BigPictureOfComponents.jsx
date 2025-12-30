import React, { useState } from "react";
import { Link } from "react-router-dom";
import { Button } from "react-bootstrap";
import CongratulationsModal from "./CongratulationsModal";

const BigPictureComponents = () => {
  // State variables for current page and modal display
  const [currentPage, setCurrentPage] = useState(1);
  const [showModal, setShowModal] = useState(false);

  // Constants for pagination
  const cardsPerPage = 4; // Number of cards per page
  const totalCards = 40; // Total number of cards

  // Event handlers
  const handleNextPage = () => setCurrentPage((prev) => prev + 1);
  const handlePrevPage = () => setCurrentPage((prev) => prev - 1);
  const handleViewProject = () => setShowModal(true);
  const handleCloseModal = () => setShowModal(false);

  // Render project cards based on current page
  const renderCards = () => {
    const cards = [];
    const startIndex = (currentPage - 1) * cardsPerPage;
    const endIndex = Math.min(startIndex + cardsPerPage, totalCards);

    for (let i = startIndex; i < endIndex; i++) {
      cards.push(
        <div key={i} className="col-12 col-sm-6 col-md-4 col-lg-3 mb-4">
          <div
            className="card shadow-sm"
            style={{ width: "100%", borderRadius: "12px" }}
          >
            <img
              className="card-img-top"
              src={`https://picsum.photos/300/200?random=${i + 1}`}
              alt={`Card ${i}`}
              style={{
                objectFit: "cover",
                height: "200px",
                borderTopLeftRadius: "12px",
                borderTopRightRadius: "12px",
              }}
            />
            <div className="card-body">
              <h5 className="card-title">Project {i + 1}</h5>
              <p className="card-text">
                Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed
                euismod magna id dui rutrum, nec vehicula ipsum eleifend.
              </p>
              <button
                className="btn btn-success w-100"
                onClick={handleViewProject}
              >
                View Project
              </button>
            </div>
          </div>
        </div>
      );
    }
    return cards;
  };

  return (
    <div className="content-wrapper py-4">
      <div className="container">
        <div className="row">{renderCards()}</div>

        <div className="d-flex justify-content-between mt-3">
          <Button
            variant="outline-dark"
            onClick={handlePrevPage}
            disabled={currentPage === 1}
          >
            Previous
          </Button>
          <Button
            variant="outline-dark"
            onClick={handleNextPage}
            disabled={currentPage * cardsPerPage >= totalCards}
          >
            Next
          </Button>
        </div>

        <div className="mt-3 text-center">
          <Link to="/topics">
            <Button variant="primary">Back to Topics</Button>
          </Link>
        </div>
      </div>

      {/* Congratulations Modal */}
      <CongratulationsModal show={showModal} handleClose={handleCloseModal} />
    </div>
  );
};

export default BigPictureComponents;

/* 
Component Demonstration:
- Displays a paginated list of project cards, with navigation buttons to go to the previous or next page.
- Each card has a "View Project" button that opens a modal when clicked.
- Includes a button styled link to navigate back to the main topics.
*/

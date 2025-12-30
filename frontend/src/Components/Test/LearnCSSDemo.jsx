import styles from "./LearnCSSDemo.module.css";

const LearnCSSDemo = () => {
    return (
        <div className={`${styles["myFavoriteBackground"]}`}>
            Learning CSS modules in React.
        </div>
    );
};

export default LearnCSSDemo;
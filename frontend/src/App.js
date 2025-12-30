import "./App.css";

import { BrowserRouter as Router, Route, Routes } from "react-router-dom";

import Footer from "./Components/Footer";
import Header from "./Components/Header";
import NotFound from "./Components/Error/NotFound";
//import LearnCSSDemo from "./Components/Test/LearnCSSDemo";
import HomePage from "./Components/Home/HomePage";
import Topics from "./Components/Topics/Topics";
import IntroductionToReact from "./Components/Introduction and Basics/IntroductionToReact";
import ReactGetStarted from "./Components/Introduction and Basics/ReactGetStarted";
import ReactUpgrade from "./Components/Introduction and Basics/ReactUpgrade";
import ReactES6 from "./Components/Introduction and Basics/ReactES6";
import ReactComponentsBasics from "./Components/Introduction and Basics/ReactComponentsBasics";
import FolderStructureReact from "./Components/Introduction and Basics/FolderStructureReact";
import ReactBoilerPlate from "./Components/Introduction and Basics/ReactBoilerPlate";
import BigPictureComponents from "./Components/Introduction and Basics/BigPictureOfComponents";

import FunctionComponentIntro from "./Components/Function-based-components/FunctionComponentIntro";
import BasicFunctionComponent from "./Components/Function-based-components/BasicFunctionComponent";
import ArrowFunctionComponent from "./Components/Function-based-components/ArrowFunctionComponent";
import NamedExportComponent from "./Components/Function-based-components/UsingNamedExportComponent";
import DefaultExportComponent from "./Components/Function-based-components/UsingDefaultExportComponent";
import UsingFunctionalComponentWithProps from "./Components/Function-based-components/UsingFunctionalComponentWithProps";
import UsingFunctionalComponentWithDestructuring from "./Components/Function-based-components/UsingFunctionalComponentWithDestructuring";
import UsingFunctionalComponentWithHooks from "./Components/Function-based-components/UsingFunctionalComponentWithHooks";

import JSXSyntaxReact from "./Components/JSX Basics/JSXSyntaxReact";

import ReactES6Introduction from "./Components/React ES6/ReactES6Introduction";
import ReactES6Classes from "./Components/React ES6/ReactES6Classes";
import ReactES6ArrowFunctions from "./Components/React ES6/ReactES6ArrowFunction";
import ThisWithRegularFunction from "./Components/React ES6/ThisWithRegularFunction";
import ThisWithArrowFunction from "./Components/React ES6/ThisWithArrowFunction";
import ES6VarLetConst from "./Components/React ES6/ES6VarLetConst";
import ArrayMethodsDemo from "./Components/React ES6/ArrayMethodsDemo";
import ES6Destructuring from "./Components/React ES6/ES6Destructuring";
import SpreadOperatorExample from "./Components/React ES6/SpreadOperatorExample";
import ES6ModulesDemo from "./Components/React ES6/ES6ModulesDemo";
import TernaryOperatorDemo from "./Components/React ES6/TernaryOperatorDemo";

import FragmentsDemo from "./Components/some-more-concepts/FragmentsDemo";
import ClassBasedComponentWithinComponent from "./Components/some-more-concepts/ClassBasedComponentWithinComponent";
import FunctionBasedComponentWithinComponent from "./Components/some-more-concepts/FunctionBasedComponentWithinComponent";
import StateAndPropsClassComponentDemo from "./Components/some-more-concepts/StateAndPropsClassComponentDemo";
import DefaultPropsDemo from "./Components/some-more-concepts/DefaultPropsDemo";
import PropsInConstructorDemo from "./Components/some-more-concepts/PropsInConstructorDemo";
import StateWithMultiplePropertiesDemo from "./Components/some-more-concepts/StateWithMultiplePropertiesDemo";
import StateChangeDemo from "./Components/some-more-concepts/StateChangeDemo";
import LifeCycleComponents from "./Components/some-more-concepts/LifeCycleComponents";
import MountingDemo from "./Components/some-more-concepts/MountingDemo";
import UpdatingDemo from "./Components/some-more-concepts/UpdatingDemo";
import UnmountingDemo from "./Components/some-more-concepts/UnmountingDemo";
import LifeCycleSummary from "./Components/some-more-concepts/LifeCycleSummary";
import EventsInReact from "./Components/some-more-concepts/EventsInReact";
import { ReactEventsClassBasedDemo } from "./Components/some-more-concepts/ReactEventsClassBasedDemo";
import { ReactEventsFunctionBasedDemo } from "./Components/some-more-concepts/ReactEventsFunctionBasedDemo";
import ConditionalRenderingDemo from "./Components/some-more-concepts/ConditionalRenderingDemo";
import ListAndKeys from "./Components/some-more-concepts/ListAndKeys";
import FormHandling from "./Components/some-more-concepts/FormHandling";
import HigherOrderComponentDemo from "./Components/some-more-concepts/HigherOrderComponentDemo";

import HooksIntro from "./Components/hooks-react/HooksIntro";
import UseStateDemo from "./Components/hooks-react/UseStateDemo";
import UseEffectDemo from "./Components/hooks-react/UseEffectDemo";
import UseNavigateDemo from "./Components/hooks-react/UseNavigateDemo";
import UseRefDemo from "./Components/hooks-react/UseRefDemo";

import FormValidationReact from "./Components/Form Validation/FormValidationReact";
import PropTypesDemo from "./Components/Form Validation/PropTypesDemo";
import FormValidationDemo from "./Components/Form Validation/FormValidationDemo";
import FormValidationThirdPartyDemo from "./Components/Form Validation/FormValidationThirdPartyDemo";
import HTTPRequestLibrariesDemo from "./Components/http-operations/HTTPRequestLibrariesDemo";
import FetchFakeAPIdemo from "./Components/http-operations/FetchFakeAPIdemo";
import FetchBugTrackingDemo from "./Components/http-operations/FetchBugTrackingDemo";

function App() {
  return (
    <div>
      <Header />
      <Router>
        <Routes>
          {/*Starting routing */}
          {/*<Route path="/" element={<SampleComponent />} /> */}
          <Route path="/" element={<HomePage />} />
          {/*This will route us to "/topics" link */}
          <Route path="/topics" element={<Topics />} />
          {/*<Route path="/test-css-modules-demo" element={<LearnCSSDemo />} />*/}
          {/*Routing for Introduction and Basics File*/}
          <Route
            path="/introduction-to-react"
            element={<IntroductionToReact />}
          />
          <Route path="/react-get-started" element={<ReactGetStarted />} />
          <Route path="/react-upgrade" element={<ReactUpgrade />} />
          <Route path="/react-es6" element={<ReactES6 />} />
          <Route
            path="/react-components-basics"
            element={<ReactComponentsBasics />}
          />
          <Route
            path="/big-picture-of-components"
            element={<BigPictureComponents />}
          />
          <Route
            path="/folder-structure-react"
            element={<FolderStructureReact />}
          />
          <Route path="/react-boilerplate" element={<ReactBoilerPlate />} />
          {/*Routing for Function-based-components*/}
          <Route
            path="/function-component-intro"
            element={<FunctionComponentIntro />}
          />
          <Route
            path="/1-basic-function-component"
            element={<BasicFunctionComponent />}
          />
          <Route
            path="/2-arrow-function-component"
            element={<ArrowFunctionComponent />}
          />
          <Route
            path="/3-named-export-function"
            element={<NamedExportComponent />}
          />
          <Route
            path="/4-default-export-component"
            element={<DefaultExportComponent />}
          />
          <Route
            path="/5-functional-component-with-props"
            element={<UsingFunctionalComponentWithProps />}
          />
          <Route
            path="/6-functional-component-with-eS6-destructuring-for-props"
            element={<UsingFunctionalComponentWithDestructuring />}
          />
          <Route
            path="/7-functional-component-with-hooks"
            element={<UsingFunctionalComponentWithHooks />}
          />
          {/*JSX Syntax Basics*/}
          <Route path="/jsx-syntax-intro" element={<JSXSyntaxReact />} />
          {/*ES6 Basics*/}
          <Route path="/react-es6-intro" element={<ReactES6Introduction />} />
          <Route path="/react-es6-classes" element={<ReactES6Classes />} />
          <Route
            path="/react-es6-arrow-functions"
            element={<ReactES6ArrowFunctions />}
          />
          <Route
            path="/react-es6-regular-function-and-this"
            element={<ThisWithRegularFunction />}
          />
          <Route
            path="/react-es6-arrow-function-and-this"
            element={<ThisWithArrowFunction />}
          />
          <Route path="/react-es6-variables" element={<ES6VarLetConst />} />
          <Route path="/react-array-methods" element={<ArrayMethodsDemo />} />
          <Route
            path="/react-es6-destructuring"
            element={<ES6Destructuring />}
          />
          <Route
            path="/react-es6-spread-operator"
            element={<SpreadOperatorExample />}
          />
          <Route path="/react-es6-modules" element={<ES6ModulesDemo />} />
          <Route
            path="/react-es6-ternary-operator"
            element={<TernaryOperatorDemo />}
          />
          {/*Some More Concepts*/}
          <Route path="/react-fragments" element={<FragmentsDemo />} />
          <Route
            path="/class-based-component-within-component"
            element={<ClassBasedComponentWithinComponent />}
          />
          <Route
            path="/function-based-component-within-component"
            element={<FunctionBasedComponentWithinComponent />}
          />
          // Inside the Router component, pass the props using the `element`
          attribute
          <Route
            path="/class-based-component-with-states-props-demo"
            element={
              <StateAndPropsClassComponentDemo message="Hello from shubham" />
            }
          />
          // Pass he props here
          <Route path="/default-props-demo" element={<DefaultPropsDemo />} /> //
          Pass he props here
          <Route
            path="/props-in-constructor"
            element={<PropsInConstructorDemo name="VIRAT KOHLI" />}
          />{" "}
          // Pass he props here
          <Route
            path="/state-with-multiple-properties"
            element={<StateWithMultiplePropertiesDemo />}
          />
          <Route path="/state-change-demo" element={<StateChangeDemo />} />
          <Route
            path="/life-cycle-component"
            element={<LifeCycleComponents />}
          />
          <Route path="/mounting-demo" element={<MountingDemo />} />
          <Route path="/updating-demo" element={<UpdatingDemo />} />
          <Route path="/unmounting-demo" element={<UnmountingDemo />} />
          <Route path="/life-cycle-summary" element={<LifeCycleSummary />} />
          <Route path="/events-in-react" element={<EventsInReact />} />
          <Route
            path="/events-in-react-class-based-demo"
            element={<ReactEventsClassBasedDemo />}
          />
          <Route
            path="/events-in-react-function-based-demo"
            element={<ReactEventsFunctionBasedDemo />}
          />
          <Route
            path="/conditional-rendering"
            element={<ConditionalRenderingDemo />}
          />
          <Route path="/list-and-keys" element={<ListAndKeys />} />
          <Route path="/form-handling" element={<FormHandling />} />
          <Route
            path="/higher-order-components"
            element={<HigherOrderComponentDemo />}
          />
          {/*React Hooks*/}
          <Route path="/react-hooks-intro" element={<HooksIntro />} />
          <Route path="/use-state-hook-demo" element={<UseStateDemo />} />
          <Route path="/use-effect-hook-demo" element={<UseEffectDemo />} />
          <Route path="/use-navigate-hook-demo" element={<UseNavigateDemo />} />
          <Route path="/use-ref-hook-demo" element={<UseRefDemo />} />
          <Route path="*" element={<NotFound />} />
          {/*Form Validation */}
          <Route
            path="/form-validation-react-intro"
            element={<FormValidationReact />}
          />
          <Route
            path="/form-validation-react-prop-types"
            element={
              <PropTypesDemo
                name="Kohli"
                age={37}
                email="kingkohli@gmail.com"
              />
            }
          />
          <Route
            path="/form-validation-react-demo"
            element={<FormValidationDemo />}
          />
          <Route
            path="/form-validation-third-party-demo"
            element={<FormValidationThirdPartyDemo />}
          />
          {/*http-operations*/}
          <Route
            path="/http-libraries-react-intro"
            element={<HTTPRequestLibrariesDemo />}
          />
          <Route
            path="/http-libraries-react-fetch-api"
            element={<FetchFakeAPIdemo />}
          />
          <Route
            path="/http-libraries-react-fetch-api-bug-tracking"
            element={<FetchBugTrackingDemo />}
          />
        </Routes>
      </Router>
      <Footer />
    </div>
  );
}

export default App;

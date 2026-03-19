import React from "react";
import "../styles/Style.css"

function Dashboard({username}) {
    return (
        <div className="dashboard-container"> 
        <h1>Hello {username}, </h1>
        <h2>Welcome to Employee Management Dashbord!</h2>
        </div>
    );
}

export default Dashboard;
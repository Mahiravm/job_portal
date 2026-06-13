import { useEffect, useState } from "react";
import { getAllApplications } from "../services/applicationService";
import "./RecruiterApplicants.css";
// import { getAllJobs } from "../services/jobService";
// import { useNavigate } from "react-router-dom";
// import { applyJob } from "../services/applicationService";
// import { getApplicationsByJob } from "../services/applicationService";


function RecruiterApplicants() {

    const [applications, setApplications] = useState([]);

    useEffect(() => {

        fetchApplications();

    }, []);

    const fetchApplications = async () => {

        try {

            const response =
                await getAllApplications();

            setApplications(response.data);

        } catch (error) {

            console.error(error);
        }
    };


//     const viewResume = (userId) => {
//     window.open(
//         `http://localhost:8080/api/resume/view/${userId}`,
//         "_blank"
//     );
// };



    return (
        <div className="applicant-container">

            <h1>
                Job Applications
            </h1>

            <table>

                <thead>

                {/* <tr>
                    <th>Application ID</th>
                    <th>User ID</th>
                    <th>Job ID</th>
                    <th>Status</th>
                    <th>Applied Date</th>
                </tr> */}

                </thead>

                <tbody>

                {/* {applications.map((app) => (

                    <tr key={app.id}>

                        <td>{app.id}</td>

                        <td>{app.userId}</td>

                        <td>{app.jobId}</td>

                        <td>{app.status}</td>

                        <td>{app.appliedAt}</td>

                    </tr>

    
    ))} */}

{applications.map(app => (
   <div key={app.id} className="applicant-card">

       <p><b>Name:</b> {app.name}</p>
        <p><b>Email:</b> {app.email}</p>
        <p><b>Status:</b> {app.status}</p>
{/* 
         <button onClick={() => viewResume(app.userId)}>
            View Resume
        </button> */}


    </div>
))}








                </tbody>

            </table>

        </div>
    );
}

export default RecruiterApplicants;
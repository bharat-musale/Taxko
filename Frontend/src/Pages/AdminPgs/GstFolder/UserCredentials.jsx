import React, { useState, useEffect } from "react";
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faEdit, faCopy, faEye, faEyeSlash } from "@fortawesome/free-solid-svg-icons";
import { useLocation } from "react-router-dom";
import { url_ } from "../../../Config";
import Swal from "sweetalert2"; // Make sure you have Swal installed and imported
import "./UserCredentials.css";

const UserCredentials = () => {
  const location = useLocation();
  const { category } = location.state || {}; // Get category from location state
  const [credentials, setCredentials] = useState({ userId: "", password: "" });
  const [isEditing, setIsEditing] = useState({ userId: false, password: false });
  const [isPasswordVisible, setIsPasswordVisible] = useState(false);
  const [isSaved, setIsSaved] = useState(false); // Track if credentials are saved
  const [isDataFetched, setIsDataFetched] = useState(false); // Track if data was fetched from backend

  const userpan = localStorage.getItem("pan");
  const storedToken = localStorage.getItem("jwtToken");

  useEffect(() => {
    if (userpan && category) {
      // Fetch the credentials
      const fetchCredentials = async () => {
        const myHeaders = new Headers();
        myHeaders.append("Authorization", `Bearer ${storedToken}`);

        const requestOptions = {
          method: "GET",
          headers: myHeaders,
          redirect: "follow"
        };

        try {
          const response = await fetch(`${url_}/GetUseridAndPasswordClient/${userpan}/${category}`, requestOptions);
          if (response.ok) {
            const data = await response.json();
            console.log("Fetched data:", data); // Debugging line
            if (data && data.userName && data.password) {
              setCredentials({ userId: data.userName, password: data.password });
              setIsSaved(true); // Set the credentials as saved
              setIsDataFetched(true); // Indicate that data was fetched from backend
            } else {
              console.error("Invalid data structure:", data); // Debugging line
              if (data && data.pan && data.password) {
                console.log("Note: The response returned 'pan' instead of 'userName'.");
                setCredentials({ userId: data.pan, password: data.password });
                setIsDataFetched(true); // Indicate that data was fetched from backend
              }
            }
          } else {
            console.error("Error fetching credentials:", response.statusText);
          }
        } catch (error) {
          console.error("Error fetching credentials:", error);
        }
      };
      fetchCredentials();
    } else {
      console.error("PAN or category not found");
    }
  }, [userpan, category, storedToken]);

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setCredentials({ ...credentials, [name]: value });
    // Reset isSaved based on whether both fields are filled or not
    if (value === "") {
      setIsSaved(false);
    } else if (credentials.userId !== "" && credentials.password !== "") {
      setIsSaved(true);
    }
  };

  const handleSave = async () => {
    const myHeaders = new Headers();
    myHeaders.append("Content-Type", "application/json");
    myHeaders.append("Authorization", `Bearer ${storedToken}`);

    const raw = JSON.stringify({
      pan: userpan,
      userName: credentials.userId,
      password: credentials.password,
      category: category,
    });

    const requestOptions = {
      method: "POST",
      headers: myHeaders,
      body: raw,
      redirect: "follow",
    };

    try {
      const response = await fetch(`${url_}/SaveClientUserNameAndPassword`, requestOptions);
      if (response.ok) {
        const result = await response.text();
        console.log("Credentials saved:", result);
        setIsEditing({ userId: false, password: false });
        setIsSaved(true); // Mark credentials as saved
        setIsDataFetched(true); // Indicate that data was fetched from backend
        Swal.fire({
          icon: "success",
          title: "Saved!",
          text: "User ID and password saved successfully.",
        });
        // Set the state to reflect saved data
        setCredentials({ userId: credentials.userId, password: credentials.password });
      } else {
        console.error("Error saving credentials:", response.statusText);
        Swal.fire({
          icon: "error",
          title: "Error!",
          text: "Failed to save user ID and password.",
        });
      }
    } catch (error) {
      console.error("Error saving credentials:", error);
      Swal.fire({
        icon: "error",
        title: "Error!",
        text: "Failed to save user ID and password.",
      });
    }
  };

  const handleUpdate = async () => {
    const myHeaders = new Headers();
    myHeaders.append("Content-Type", "application/json");
    myHeaders.append("Authorization", `Bearer ${storedToken}`);

    const raw = JSON.stringify({
      userName: credentials.userId,
      password: credentials.password,
      category: category,
    });

    const requestOptions = {
      method: "PUT",
      headers: myHeaders,
      body: raw,
      redirect: "follow",
    };

    try {
      const response = await fetch(`${url_}/Update_UserNamePassword/${userpan}/${category}`, requestOptions);
      if (response.ok) {
        const result = await response.text();
        console.log("Credentials updated:", result);
        setIsEditing({ userId: false, password: false });
        Swal.fire({
          icon: "success",
          title: "Updated!",
          text: "User ID and password updated successfully.",
        });
      } else {
        console.error("Error updating credentials:", response.statusText);
        Swal.fire({
          icon: "error",
          title: "Error!",
          text: "Failed to update user ID and password.",
        });
      }
    } catch (error) {
      console.error("Error updating credentials:", error);
      Swal.fire({
        icon: "error",
        title: "Error!",
        text: "Failed to update user ID and password.",
      });
    }
  };

  const copyToClipboard = (text) => {
    navigator.clipboard.writeText(text);
    alert(`${text} copied to clipboard`);
  };

  const togglePasswordVisibility = () => {
    setIsPasswordVisible(!isPasswordVisible);
  };

  return (
    <div style={{ display: "flex", justifyContent: "space-between", width: "100%" }}>
      <div style={{ display: "flex", alignItems: "center", marginRight: "15px", position: "relative" }}>
        <label htmlFor="userId" style={{ marginRight: "7px", marginTop: "8px" }}>User ID:</label>
        <input
          className="round"
          type="text"
          id="userId"
          name="userId"
          value={credentials.userId}
          onChange={handleInputChange}
          disabled={!isEditing.userId}
          style={{ marginRight: "5px", paddingRight: "40px", width: "200px" }}
        />
        <FontAwesomeIcon
          icon={faEdit}
          style={{ position: "absolute", right: "30px", cursor: "pointer", color: "#FFC300" }}
          onClick={() => setIsEditing({ ...isEditing, userId: !isEditing.userId })}
        />
        <FontAwesomeIcon
          icon={faCopy}
          style={{ position: "absolute", right: "10px", cursor: "pointer", color: "#FFC300" }}
          onClick={() => copyToClipboard(credentials.userId)}
        />
      </div>
      <div style={{ display: "flex", alignItems: "center", marginRight: "10px", position: "relative" }}>
        <label htmlFor="password" style={{ marginRight: "5px", marginTop: "8px" }}>Password:</label>
        <input
          className="round"
          type={isPasswordVisible ? "text" : "password"}
          id="password"
          name="password"
          value={credentials.password}
          onChange={handleInputChange}
          disabled={!isEditing.password}
          style={{ marginRight: "5px", paddingRight: "60px", width: "200px" }}
        />
        <FontAwesomeIcon
          icon={isPasswordVisible ? faEyeSlash : faEye}
          style={{ position: "absolute", right: "50px", cursor: "pointer", color: "#FFC300" }}
          onClick={togglePasswordVisibility}
        />
        <FontAwesomeIcon
          icon={faEdit}
          style={{ position: "absolute", right: "30px", cursor: "pointer", color: "#FFC300" }}
          onClick={() => setIsEditing({ ...isEditing, password: !isEditing.password })}
        />
        <FontAwesomeIcon
          icon={faCopy}
          style={{ position: "absolute", right: "10px", cursor: "pointer", color: "#FFC300" }}
          onClick={() => copyToClipboard(credentials.password)}
        />
      </div>
      {(isDataFetched && credentials.userId !== "" && credentials.password !== "") ? (
        <button onClick={handleUpdate}>Update</button>
      ) : (
        <button onClick={handleSave}>Save</button>
      )}
    </div>
  );
};

export default UserCredentials;

import React, { useState } from "react";
import { FaTrashAlt } from "react-icons/fa";
import InputField from "../../../components/InputField/InputField";
import styles from "./AddDirector.module.css";

const AddDirector = () => {
  const [directors, setDirectors] = useState([
    { name: "", pan: "", din: "", mobile: "" },
  ]);
  const [editingIndex, setEditingIndex] = useState(null);
  const [editedDirector, setEditedDirector] = useState({});

  const addDirector = () => {
    setDirectors([...directors, { name: "", pan: "", din: "", mobile: "" }]);
  };

  const handleInputChange = (index, e) => {
    const { name, value } = e.target;
    const newDirectors = [...directors];
    newDirectors[index][name] = value;
    setDirectors(newDirectors);
  };

  const removeDirector = (index, director) => {
    const updatedDirectors = [...directors];
    updatedDirectors.splice(index, 1);
    setDirectors(updatedDirectors);
  };

  const startEditing = (index) => {
    setEditingIndex(index);
    setEditedDirector(directors[index]);
  };

  const saveChanges = () => {
    const updatedDirectors = [...directors];
    updatedDirectors[editingIndex] = editedDirector;
    setDirectors(updatedDirectors);
    setEditingIndex(null);
    setEditedDirector({});
  };

  return (
    <div className={styles.directorForm}>
      {directors.map((director, index) => (
        // director_  for unique director name 1,2,3 to manage add or remove
        <div
          key={index}
          name={`director_${index + 1}`}
          style={{
            border: "1px solid #ccc",
            padding: "10px",
            borderRadius: "5px",
            backgroundColor: "#F7F8FF",
            marginBottom: "10px",
          }}
        >
          <p>Director {index + 1}</p>
          <InputField
            lblname={`Name`}
            placeholder={`Enter Director Name ${index + 1}`}
            value={director.name}
            name="name"
            onChange={(e) => handleInputChange(index, e)}
            style={{ width: "7%" }}
          />

          <div className="row">
            <div className="col">
              <InputField
                className={"w-[4%] inputLabel"}
                lblname="PAN"
                placeholder="Enter Your Pan"
                value={director.pan}
                name="pan"
                onChange={(e) => handleInputChange(index, e)}
                style={{ width: "20%" }}
              />
            </div>
            <div className="col">
              <InputField
                lblname="DIN"
                placeholder="Enter Your Din"
                value={director.din}
                name="din"
                onChange={(e) => handleInputChange(index, e)}
                style={{ width: "15%" }}
              />
            </div>
            <div className="col">
              <InputField
                lblname="Mobile no"
                placeholder="Enter Your Mobile No"
                value={director.mobile}
                name="mobile"
                onChange={(e) => handleInputChange(index, e)}
                style={{ width: "50%" }}
              />
            </div>
          </div>
          <div className="d-grid gap-2 d-md-flex justify-content-md-end">
            {editingIndex === index ? (
              <>
                <button className="button" onClick={saveChanges}>
                  SAVE
                </button>
                <button
                  className="button"
                  onClick={() => setEditingIndex(null)}
                >
                  CANCEL
                </button>
              </>
            ) : (
              <button className="button" onClick={() => startEditing(index)}>
                EDIT
              </button>
            )}
            {/* <button
                      className="button"
                      onClick={() => removeDirector(index, director)}
                    >
                      REMOVE
                    </button> */}
            <span onClick={() => removeDirector(index, director)}>
              <FaTrashAlt style={{ color: "red", marginTop: "18px" }} />
            </span>
          </div>
        </div>
      ))}
      <div className="d-grid gap-2 d-md-flex justify-content-md-end">
        <button className="button" onClick={addDirector}>
          ADD
        </button>
      </div>
    </div>
  );
};

export default AddDirector;

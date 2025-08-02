
import styles from '../MCAclients/ListOfDirector.module.css';
import DirectorDetailsPopup from './DirectorDetailsPopup';
import React, { useCallback, useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { url_ } from '../../../Config';
import { FaEye, FaCheck, FaTimes } from 'react-icons/fa';

const ListOfDirector = () => {

  const Navigate = useNavigate();
  const [tcdata, setTcdata] = useState([]);
  const [searchQuery, setSearchQuery] = useState("");
  const sub_userid = window.localStorage.getItem('Sub_user_id');
  const [selectedDirectorView, setSelectedDirectorView] = useState(null);

  const Sub_category = localStorage.getItem(`Category`)


  const totalLOD = useCallback(() => {
    const user_id = window.localStorage.getItem("user_id");
    const storedToken = window.localStorage.getItem("jwtToken");
    const url = `${url_}/GetDirectorListByUserid/${user_id}`;
    try {
      fetch(url, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${storedToken}`
        }


      })
        .then(response => response.json())
        .then(data => {
          setTcdata(data);
          console.log("McaDirector", data);
          if (Sub_category !== "Sub User") {
            setTcdata(data);
            console.log("Mca", data)
          } else {
            const filteredResult = data.filter(item => item.sub_userid === sub_userid);
            setTcdata(filteredResult);

          }
        });
    } catch (error) {
      console.warn("Error on function calling...");
    }
  }, []);






  useEffect(() => {
    totalLOD();
  }, [totalLOD])
  const Goto = (client_data) => {
    Navigate('myfolder', {
      state: {

        client_information: client_data
      },
    });
    // console.log(client_data)

  }

  const handleViewDIN = (directorData) => {
    setSelectedDirectorView(directorData);
    //console.log("Viewing DIN KYC for:", directorData);

  };
  const handleClosePopup = () => {
    setSelectedDirectorView(null);
  };


  function GoBack() {
    window.history.back(); // This will navigate to the previous page in the browser's history
  }
  function GoToUpdateBack(itemsclientId) {
    Navigate(`Cupdate/${itemsclientId}`, { state: { sentTotitle: "noNavigate" } })
  }

  return (
    <div>
      <div>
        <div>
          <form>
            <div className="form-row m-4 d-flex align-items-center">
              <div style={{ fontSize: "xxx-large", cursor: "pointer" }} onClick={GoBack}>
                &#8617;&nbsp;
              </div>
              <div className="col-9">
                <input
                  type="text"
                  className={`form-control ${styles.round}`}
                  placeholder="Search Company by Name/ Director PAN"
                  value={searchQuery}
                  onChange={(e) => setSearchQuery(e.target.value)}
                />
                <div className={styles.search}>
                  <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" className="bi bi-search" viewBox="0 0 16 16">
                    <path d="M11.742 10.344a6.5 6.5 0 1 0-1.397 1.398h-.001c.03.04.062.078.098.115l3.85 3.85a1 1 0 0 0 1.415-1.414l-3.85-3.85a1.007 1.007 0 0 0-.115-.1zM12 6.5a5.5 5.5 0 1 1-11 0 5.5 5.5 0 0 1 11 0z" />
                  </svg>
                </div>
              </div>
              {Sub_category !== "Sub User" ? (
                <div className="col-2">
                  <div className={`${styles.Cbtn_submit}`}>
                    <Link to='adddirector'>
                      <input type="submit" value="ADD Director" /></Link>
                  </div>
                </div>
              ) : (
                <></>
              )}
            </div>
          </form>
        </div>
      </div>
      <div className={`container m-8 $ {styles.container}`} >
        <table className="table">
          <thead>
            <tr>
              <th scope="col">Sr.No</th>
              <th scope="col">Director Name</th>
              <th scope="col">Director PAN</th>
              <th scope="col">Mobile</th>
              <th scope="col">Company Name</th>
              {/* <th scope="col">Company Pan</th> */}
              <th scope="col">DIN KYC</th>

            </tr>
          </thead>

          <tbody>
            {tcdata
              .filter(item =>
                (item.companyName && item.companyName.toLowerCase().includes(searchQuery.toLowerCase())) ||
                (item.directorPan && item.directorPan.toLowerCase().includes(searchQuery.toLowerCase()))
              )

              .map((items, index) => (
                <tr key={index}>
                  <td>{index + 1}</td>
                  <td>{items.name}</td>
                  <td onClick={() => Goto(items)} className='text-primary' style={{ cursor: "pointer" }}>{items.directorPan}</td>
                  <td>{items.mobile}</td>
                  <td>{items.companyName}</td>
                  {/* <td onClick={() => Goto(items)} className='text-primary' style={{ cursor: "pointer" }}>{items.companyPan}</td> */}
                  {/* <Link to={`myfolder/${items.mcaid}`} className='h6'> */}


                  {/* </Link> */}

                  {/* <td>{items.telephone}</td> */}
                  <td>
                    {items.dinKyc ? <FaCheck style={{ color: 'green' }} /> : <FaCheck style={{ color: 'red' }} />}
                    <FaEye className="ml-2" color="black" style={{ cursor: 'pointer' }} onClick={() => handleViewDIN(items)} />

                  </td>


                </tr>
              ))}
          </tbody>
        </table>
      </div>
      {selectedDirectorView && (
        <DirectorDetailsPopup director={selectedDirectorView} onClose={handleClosePopup} />
      )}

    </div>
  )
}

export default ListOfDirector

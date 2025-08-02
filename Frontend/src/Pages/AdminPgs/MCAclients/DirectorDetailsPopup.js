
import React from 'react';
import styles from './DirectorDetailsPopup.module.css';

const DirectorDetailsPopup = ({ director, onClose }) => {
  console.log(director)
  if (!director) return null;

  return (
    <div className={styles.overlay}>
      <div className={styles.popup}>
        {/* <div className={styles.popupHeader}>
          <p className={styles.dinKycStatus}>DIN KYC Status</p>
            </div> */}
        <div className={styles.popupContent}>
          <p>Director Name: <span className={styles.bold}>{director.name}</span></p>
          <p>Company Name: <span className={styles.bold}>{director.companyName}</span></p>
          <p>DOB: <span className={styles.bold}>{director.dob}</span></p>
          <p>PAN: <span className={styles.bold}>{director.directorPan}</span></p>
          {/* <p>CPAN: <span className={styles.bold}>{director.companyPan}</span></p> */}
          <p>Mobile: <span className={styles.bold}>{director.mobile}</span></p>
          <p>Email: <span className={styles.bold}>{director.directorEmail}</span></p>
          <p>Address: <span className={styles.bold}>{director.directorAddress}</span></p>
          <p>PIN Code: <span className={styles.bold}>{director.pinCode}</span></p>
          <p>State: <span className={styles.bold}>{director.state}</span></p>
          <p>Residential Status: <span className={styles.bold}>{director.residentialStatus}</span></p>
          <p>InvestNow Email: <span className={styles.bold}>{director.investNowEmail}</span></p>
          <div>
          
          <button className={styles.closeButton} onClick={onClose}>OK</button>
        </div>
        


        </div>
      </div>
    </div>
  );
};

export default DirectorDetailsPopup;

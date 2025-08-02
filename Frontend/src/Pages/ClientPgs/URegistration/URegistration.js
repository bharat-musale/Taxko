import React, { useEffect, useState } from "react";

import styles from "./URegistration.module.css";

import RadioInput from "../../../components/RadioField/RadioInput";
import { url_ } from "../../../Config";
import swal from "sweetalert2";
import { useNavigate } from "react-router-dom";

import formfields from "./formfields";
import InputType from "./InputType";
import InputField from "../../../components/InputField/InputField";
import { FaTrashAlt } from "react-icons/fa";

const URegistration = () => {
  const Navigate = useNavigate();
  // Access JWT token and remove double quotes
  const user_id = window.localStorage.getItem("user_id");
  const user_pan = window.localStorage.getItem("pan");
  const storedToken = window.localStorage.getItem("jwtToken");
  // const cleanedToken = window.storedToken.replace(/^"(.*)"$/, '$1');

  const [isNameNull, setIsNameNull] = useState(true);
  const [isProfessionNull, setIsProfessionNull] = useState(true);
  const [isValidEmail, setIsValidEmail] = useState(true);
  const [isValidMobile, setIsValidMobile] = useState(true);
  const [isValidPAN, setIsValidPAN] = useState(true);
  const [isValidPIN, setIsValidPIN] = useState(true);
  const [fieldDisable, setFieldDisable] = useState("");
  const [SUbmitbtn, setSUbmitbtn] = useState(false);

  const [Income_Tax_Radio, setIncome_Tax_Radio] = useState(false);
  const [GST_Radio, setGST_Radio] = useState(false);
  const [Both_Radio, setBoth_Radio] = useState(false);
  const [MCA_Radio, setMCA_Radio] = useState(false);
  const [selectedCompanyType, setSelectedCompanyType] = useState("");
  const [directors, setDirectors] = useState([
    { name: "", pan: "", din: "", mobile: "" },
  ]);
  const [directorCount, setDirectorsCount] = useState(0);
  const [editingIndex, setEditingIndex] = useState(null); // State to track which director is being edited
  const [editedDirector, setEditedDirector] = useState({});
  const [directorPANError, setDirectorPANError] = useState(false);
  const [panErrorState, setPanErrorState] = useState(false);

  //add director
  const addDirector = () => {
    setDirectors([...directors, { name: '', pan: '', din: '', mobile: '', email: '' }]);
    setDirectorsCount(directorCount + 1);
  };

  const handleInputChange = (index, e) => {
    const { name, value } = e.target;
    const newDirectors = [...directors];
    let newValue = value;

    // Validation for mobile numbers
    if (name === "mobile") {
      // Only allow digits in the input
      newValue = value.replace(/\D/g, "");
      newDirectors[index][name] = newValue.slice(0, 10); // Limit to 10 digits
    }
    // Validation for DIN numbers
    else if (name === "din") {
      // Only allow digits in the input
      newValue = value.replace(/\D/g, "");
      newDirectors[index][name] = newValue.slice(0, 9); // Limit to 8 digits
    }
    // Convert PAN to uppercase and ensure 10-character length
    else if (name === "pan") {
      newValue = value.toUpperCase();
      // Limit to 10 characters for PAN
      newValue = newValue.slice(0, 10);
      if (newValue.length !== 10) {
        console.log("PAN should be exactly 10 characters long.");
        //alert("Check Pan no")
        // setDirectorPANError(true);
      }
      if (name === "pan") {
        newValue = value.toUpperCase();
        // Check if the director PAN is the same as the company PAN
        if (newValue === formdata.pan) {
          setDirectorPANError(true);
        } else {
          setDirectorPANError(false);
        }
      }

      newDirectors[index][name] = newValue;
    }
    else {
      newDirectors[index][name] = value;
    }

    setDirectors(newDirectors);

    // Check for unique PAN in directors
    const panSet = new Set(newDirectors.map(director => director.pan));
    setDirectorPANError(panSet.size !== newDirectors.length);
  };

  // Remove Director 

  const removeDirector = (index, director) => {
    console.log(`Removing director ${index + 1}: ${director.name}`);
    const updatedDirectors = [...directors];
    updatedDirectors.splice(index, 1);
    setDirectors(updatedDirectors);
    console.log("Removed Director Data:", director);
  };

  // const showdirector =()=>{
  //   console.log(directors);
  // }

  //Edit and save Director 
  const startEditing = (index) => {
    console.log(`Editing director ${index + 1}`);
    setEditingIndex(index);
    setEditedDirector(directors[index]); // Set the edited data to the current director data
  };

  const saveChanges = () => {
    console.log(`saving changes ${editingIndex + 1}`);

    const updatedDirectors = [...directors];
    updatedDirectors[editingIndex] = editedDirector;
    setDirectors(updatedDirectors);

    // Reset editing state
    setEditingIndex(null);
    setEditedDirector({});
    console.log("Saved Director Data:", editedDirector);
  };

  const [mailList, setMailList] = useState([
    {
      val: "Other",
      option_name: "Other",
    },
  ]);
  const [GSTINValidation, setGSTINValidation] = useState("");
  const [formdata, setFormdata] = useState({
    gstin: "",
    gstinname: "",
    gstinaddress: "",
    address: "",
    email: "",
    mobile: "",
    pan: "",
    pin_code: "",
    profession: "",
    state: "",
    invest_now_email: "",
    telephone: "",
    category: "",
    dob: "",
    name: "",
    residential_status: "",
    userid: `${user_id}`,
  });

  useEffect(() => {
    fetchMailList();
  }, []);

  async function fetchMailList() {
    var myHeaders = new Headers();
    myHeaders.append("Authorization", `Bearer ${storedToken}`);

    var requestOptions = {
      method: "GET",
      headers: myHeaders,
      redirect: "follow",
    };

    try {
      const response = await fetch(
        `${url_}/Invest_now/get_all/by-pan/${user_pan}`,
        requestOptions
      );
      const result = await response.json();

      const updateItems = [...mailList];
      result.map((item) => {
        updateItems.push({
          id: item.id,
          pan: item.pan,
          val: item.investNow_Email,
          option_name: item.investNow_Email,
        });
      });
      // console.log(updateItems)
      setMailList(updateItems);
    } catch (error) {
      console.log(error);
    }
  }

  const handleChange = async (e) => {
    const { name, value } = e.target;

    if (name === "pan") {
      if (value.length === 10) {
        FetchClientDATA(value);
      }
      // console.log(value)
    }

    //=============================================================================
    switch (name) {
      case "name":
        setFormdata({ ...formdata, [e.target.name]: e.target.value });
        if (!e.target.value) {
          setIsNameNull(false);
        } else {
          setIsNameNull(true);
        }
        break;

      case "profession":
        setFormdata({ ...formdata, [e.target.name]: e.target.value });
        if (!e.target.value) {
          setIsProfessionNull(false);
        } else {
          setIsProfessionNull(true);
        }
        break;

      case "email":
        setFormdata({ ...formdata, [e.target.name]: e.target.value });
        //---Basic Email Validation
        const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        setIsValidEmail(emailPattern.test(e.target.value));
        break;

      case "pan":
        const userPAN = e.target.value;
        const uppercaseName = userPAN.toUpperCase();
        setFormdata({ ...formdata, [e.target.name]: uppercaseName });
        //---Basic PAN Validation
        const panPattern = /^[A-Z]{5}[0-9]{4}[A-Z]{1}$/;
        setIsValidPAN(panPattern.test(uppercaseName));
        break;

      case "mobile":
        setFormdata({ ...formdata, [e.target.name]: value.replace(/\D/g, "") });
        e.target.value = value.replace(/\D/g, "");
        // Basic mobile validation
        const mobilePattern = /^[789]\d{9}$/;
        setIsValidMobile(mobilePattern.test(e.target.value));
        break;

      case "pin_code":
        setFormdata({ ...formdata, [e.target.name]: value.replace(/\D/g, "") });
        e.target.value = value.replace(/\D/g, "");
        // Basic pin code validation
        const pinPattern = /^[1-9]{1}[0-9]{5}$/;
        setIsValidPIN(pinPattern.test(e.target.value));
        // if (e.target.value.length > 5) {
        //   FetchStateFromPincode(e.target.value)
        // }
        break;

      case "telephone":
        setFormdata({ ...formdata, [e.target.name]: value.replace(/\D/g, "") });
        e.target.value = value.replace(/\D/g, "");
        break;

      case "invest_now_email":
        const index = formfields.findIndex(
          (item) => item.name === "invest_now_email"
        );
        if (index !== -1) {
          if (
            formfields[index].type === "dropdown" &&
            e.target.value === "Other"
          ) {
            formfields[index].type = "text";
            if (e.target.value === "Other") {
              setFormdata({ ...formdata, [e.target.name]: "" });
              e.target.value = "";
            }
          } else if (
            formfields[index].type === "dropdown" &&
            e.target.value !== "Other"
          ) {
            formfields[index].type = "dropdown";
            setFormdata({ ...formdata, [e.target.name]: e.target.value });
          } else {
            setFormdata({ ...formdata, [e.target.name]: e.target.value });
          }
        }
      case "gstinname":
        setFormdata({ ...formdata, [e.target.name]: value.replace(/\d/g, "") });

        break;
      case "gstin":
        setFormdata({ ...formdata, [e.target.name]: value.toUpperCase() });

        break;

      default:
        setFormdata({ ...formdata, [e.target.name]: e.target.value });
    }
  };

  const FetchStateFromPincode = async (value) => {
    try {
      const response = await fetch(
        `https://api.postalpincode.in/pincode/${value}`
      );
      const result = await response.json();
      // console.log(result[0].PostOffice[0].State)
      setFormdata({ ...formdata, state: result[0].PostOffice[0].State });
    } catch (error) {
      console.log(error);
    }
  };

  const FetchClientDATA = async (Cpan) => {
    var myHeaders = new Headers();
    myHeaders.append("Authorization", `Bearer ${storedToken}`);

    var requestOptions = {
      method: "GET",
      headers: myHeaders,
      redirect: "follow",
    };

    try {
      const response = await fetch(`${url_}/pan?pan=${Cpan}`, requestOptions);
      const result = await response.json();
      console.log(result);

      const extractedData = result.users[0];

      let usersLength = result.users;

      if (usersLength.length === 2) {
        swal.fire("Client Already registered for Income Tax and GST");
        setFormdata({
          pan: "",
        });
      } else if (result.users[0].category === "Both") {
        swal.fire("Client Already registered for Income Tax and GST");
        setFormdata({
          pan: "",
        });
      } else if (result.users[0].userid == user_id) {
        swal.fire(`Client Already registered for ${extractedData.category}`);
        setFieldDisable(true);
        setIncome_Tax_Radio(true);
        setGST_Radio(true);
        setFormdata(extractedData);
      } else {
        if (result.users[0].category === "GST") {
          swal.fire(`Client Already registered for ${extractedData.category}`);
          setFieldDisable(true);
          setGST_Radio(true);
          setBoth_Radio(true);
          setFormdata(extractedData);
        } else {
          swal.fire(`Client Already registered for ${extractedData.category}`);
          setFieldDisable(true);
          setIncome_Tax_Radio(true);
          setBoth_Radio(true);
          setFormdata(extractedData);
        }
      }
    } catch (error) {
      console.log("error", error);
    }
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    // console.log(formdata.invest_now_email)

    if (!formdata.name) {
      setIsNameNull(false);
    }

    if (!formdata.profession) {
      setIsProfessionNull(false);
    }

    // Email Validation
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    setIsValidEmail(emailPattern.test(formdata.email));

    // PAN Validation
    const panPattern = /^[A-Z]{5}[0-9]{4}[A-Z]{1}$/;
    setIsValidPAN(panPattern.test(formdata.pan));

    // Mobile Validation
    const mobilePattern = /^[789]\d{9}$/;
    setIsValidMobile(mobilePattern.test(formdata.mobile));

    const pinPattern = /^[1-9]{1}[0-9]{5}$/;
    setIsValidPIN(pinPattern.test(formdata.pin_code));

    //Director form Duplication entry
    const panSet = new Set();
    const dinSet = new Set();
    const mobileSet = new Set();
    let isPANValid = true;
    let isDINValid = true;
    let isMobileValid = true;
    let isOtherPANValid = true;

    directors.forEach((director, index) => {
      if (!panSet.has(director.pan)) {
        panSet.add(director.pan);
      } else {
        isPANValid = false;
      }

      if (!dinSet.has(director.din)) {
        dinSet.add(director.din);
      } else {
        isDINValid = false;
      }

      if (!mobileSet.has(director.mobile)) {
        mobileSet.add(director.mobile);
      } else {
        isMobileValid = false;
      }

      // Check if PAN is different from other PANs
      if (director.pan === formdata.pan) {
        isOtherPANValid = false;
      }
    });

    if (!isPANValid) {
      // Handle duplicate PAN error
      swal.fire("Failed!", "Duplicate PANs detected among directors", "error");
      return;
    }

    if (!isDINValid) {
      // Handle duplicate DIN error
      swal.fire("Failed!", "Duplicate DINs detected among directors", "error");
      return;
    }

    if (!isMobileValid) {
      // Handle duplicate mobile number error
      swal.fire("Failed!", "Duplicate mobile numbers detected among directors", "error");
      return;
    }

    if (!isOtherPANValid) {
      // Handle PAN conflict error
      swal.fire("Failed!", "Director PAN cannot be same as Company PAN", "error");
      return;
    }

    // Check Form Fields
    if (
      formdata.category === "GST" || formdata.category === "Both"
        ? !formdata.name ||
        !formdata.profession ||
        !isValidPAN ||
        !isValidMobile ||
        !isValidPIN ||
        !isValidEmail ||
        !formdata.category ||
        !formdata.gstin ||
        !formdata.gstinname ||
        !formdata.gstinaddress
        : !formdata.name ||
        !formdata.profession ||
        !isValidPAN ||
        !isValidMobile ||
        !isValidPIN ||
        !isValidEmail ||
        !formdata.category
    ) {
      swal.fire("Failed!", "Please fill the mandatory fields!!", "error");
      console.log(formdata);
      return;
    } else {
      console.log(formdata);

      swal.fire({
        title: "Registering Client.",
        text: "Please wait...",
        showConfirmButton: false,
        onBeforeOpen: () => {
          swal.showLoading();
        },
      });

      try {
        const myHeaders = new Headers();
        myHeaders.append("Content-Type", "application/json");
        myHeaders.append("Authorization", `Bearer ${storedToken}`);

        const raw = JSON.stringify({
          name: formdata.name,
          dob: formdata.dob,
          profession: formdata.profession,
          pan: formdata.pan,
          telephone: formdata.telephone,
          mobile: formdata.mobile,
          email: formdata.email,
          address: formdata.address,
          pin_code: formdata.pin_code,
          state: formdata.state,
          residential_status: formdata.residential_status,
          category: formdata.category,
          userid: user_id,
          invest_now_email: formdata.invest_now_email,
          gstin:
            formdata.category === "GST" || formdata.category === "Both"
              ? formdata.gstin
              : ``,
          gstinname:
            formdata.category === "GST" || formdata.category === "Both"
              ? formdata.gstinname
              : ``,
          gstinaddress:
            formdata.category === "GST" || formdata.category === "Both"
              ? formdata.gstinaddress
              : ``,
        });

        const requestOptions = {
          method: "POST",
          headers: myHeaders,
          body: raw,
          redirect: "follow",
        };

        const response = await fetch(`${url_}/createclient`, requestOptions);
        const result = await response.text();

        /////////////////////////////////////////////************************** */
        console.log(result);
        if (response.status === 200) {
          swal.fire("Success!", `${result}`, "success");
          setFormdata({
            address: "",
            email: "",
            mobile: "",
            pan: "",
            pin_code: "",
            profession: "",
            state: "",
            telephone: "",
            category: "",
            dob: "",
            name: "",
            residential_status: "",
            userid: "",
            invest_now_email: "",
          });
          setFieldDisable(false);
          Navigate(-1);
        } else {
          swal.fire("Failed!", `${result}`, "error");
        }
      } catch (error) {
        console.error("error", error);
      }
    }
  };


  const handleMcasubmit = async () => {
    const panSet = new Set(directors.map(director => director.pan));
    if (panSet.has(formdata.pan)) {
      swal.fire("Error", "Company PAN and director PANs cannot be the same", "error");
      return;
    }

    if (!selectedCompanyType) {
      swal.fire("Failed!", "Please select a company category", "error");
      return;
    }
    swal.fire({
      title: 'Registering Client.',
      text: 'Please wait...',
      showConfirmButton: false,
      onBeforeOpen: () => {
        swal.showLoading();
      },
    });

    let currentDate = new Date();
    let year = currentDate.getFullYear();
    let month = String(currentDate.getMonth() + 1).padStart(2, '0');
    let day = String(currentDate.getDate()).padStart(2, '0');
    const currentRegDate = `${year}-${month}-${day}`

    console.log(currentRegDate);
    try {
      const myHeaders = new Headers();
      myHeaders.append("Content-Type", "application/json");
      myHeaders.append("Authorization", `Bearer ${storedToken}`);
      // console.log("Selected Company Type:", formdata.setSelectedCompanyType);
      // console.log('Objective Value:', formdata.objective); 

      const raw = JSON.stringify({

        "category": formdata.category,
        "companyCategory": selectedCompanyType,
        "companyName": formdata.company_name,
        "doi": formdata.dob,
        "objective": formdata.objective,
        "pan": formdata.pan,
        "mobile": formdata.mobile,
        "telephone": formdata.telephone,
        "email": formdata.email,
        "address": formdata.address,
        "pincode": formdata.pin_code,
        "state": formdata.state,
        "status": formdata.status,
        "investNowEmail": formdata.invest_now_email,
        "regDate": currentRegDate,
        "userid": user_id

      });

      const requestOptions = {
        method: "POST",
        headers: myHeaders,
        body: raw,
        redirect: "follow"
      };

      const response = await fetch(`${url_}/SaveMCA`, requestOptions);
      const result = await response.text();
      // console.log(result);
      if (response.status === 200) {
        await handleDirector(formdata.pan, user_id);
        // swal.fire("Success!",  "success");
        swal.fire("Success!", "MCA is registered!", "success");
        setFormdata({
          // company_name:"",
          //  Objective:"",
          address: "",
          email: "",
          mobile: "",
          pan: "",
          pin_code: "",
          profession: "",
          state: "",
          telephone: "",
          category: "",
          dob: "",
          name: "",
          residential_status: "",
          userid: "",
          invest_now_email: ""
        });
        setFieldDisable(false)
        Navigate(-1)
      } else {
        swal.fire("Failed!", `${result}`, "error");
      }
    } catch (error) {
      console.error('error', error);
    }


  }
  ///// 
  // const directorData = directors.map(director => ({
  //   name: director.name,
  //   directorPan: director.pan,
  //   mobile: director.mobile,
  //   din_no: director.din,
  // }));


  const handleDirector = async () => {
    try {
      const myHeaders = new Headers();
      myHeaders.append("Content-Type", "application/json");
      myHeaders.append("Authorization", `Bearer ${storedToken}`);

      const directorData = directors.map(director => ({
        name: director.name,
        directorPan: director.pan,
        directorEmail: director.email,
        state: director.state,
        mobile: director.mobile,
        dob: director.dob,
        pinCode: director.pincode,
        residentialStatus: director.rstatus,
        investNowEmail: director.inowemail,
        directorAddress: director.address,
        mobile: director.mobile,
        din_no: director.din,
        companyPan: formdata.pan,
        companyName: formdata.company_name,
        userid: user_id,


      }));

      const raw = JSON.stringify(directorData);

      const requestOptions = {
        method: "POST",
        headers: myHeaders,
        body: raw,
        redirect: "follow"
      };

      const response = await fetch(`${url_}/SaveMCA_Director`, requestOptions);
      const result = await response.text();

      console.log(result); // Log the result for debugging

    } catch (error) {
      console.log(error);
    }
  }

  const isGSTINExits = async (name, GSTIN_value) => {
    try {
      const myHeaders = new Headers();
      myHeaders.append("Authorization", `Bearer ${storedToken}`);

      const requestOptions = {
        method: "GET",
        headers: myHeaders,
        redirect: "follow",
      };

      const response = await fetch(
        `${url_}/checkValuePresence/gstin?gstin=${GSTIN_value}`,
        requestOptions
      );
      const result = await response.text();
      console.log(response.status);
      console.log(result);

      if (result === "Value is not present") {
        setFormdata({ ...formdata, [name]: GSTIN_value.toUpperCase() });
      } else {
        swal.fire("", `GSTIN already exits!`, "warning");
        setFormdata({ ...formdata, [name]: "" });
      }
    } catch (error) {
      console.log(error);
    }
  };

  return (
    <div>
      <div className={styles.right}>
        <div className={styles.regtitle} style={{ textAlign: "center" }}>
          <span>CLIENT REGISTRATION FORM</span>
        </div>
        <div className={styles.regform}>
          {/* <form > */}

          <div className={styles.radio}>
            <RadioInput
              name="category"
              label="Income Tax"
              value="Income_Tax"
              checked={formdata.category === "Income_Tax"}
              onChange={handleChange}
              manadatory="*"
              disabled={Income_Tax_Radio}
            />
            <RadioInput
              name="category"
              label="GST"
              value="GST"
              checked={formdata.category === "GST"}
              onChange={handleChange}
              manadatory="*"
              disabled={GST_Radio}
            />
            <RadioInput
              name="category"
              label="Both"
              value="Both"
              checked={formdata.category === "Both"}
              onChange={handleChange}
              manadatory="*"
              disabled={Both_Radio}
            />
            <RadioInput
              name="category"
              label="MCA"
              value="MCA"
              checked={formdata.category === "MCA"}
              onChange={handleChange}
              manadatory="*"
              disabled={MCA_Radio}
            />
          </div>
          {formdata.category === "MCA" && ( // Render company name field only if MCA is selected
            <>
              <div className={styles.company_name}>
                <input type="button" id="privatelimited" name="companyType" value="Private Limited" className={`h6 ${styles.button} ${selectedCompanyType === 'Private Limited' ? `${styles.clikedbtn}` : ``}`} style={{ marginRight: '10px' }} onClick={() => setSelectedCompanyType('Private Limited')} />
                <input type="button" id="publiclimited" name="companyType" value="Public Limited" className={`h6 ${styles.button} ${selectedCompanyType === 'Public Limited' ? `${styles.clikedbtn}` : ``}`} style={{ marginRight: '10px' }} onClick={() => setSelectedCompanyType('Public Limited')} />
                <input type="button" id="llp" name="companyType" value="LLP" className={`h6 ${styles.button} ${selectedCompanyType === 'LLP' ? `${styles.clikedbtn}` : ``}`} style={{ marginRight: '10px' }} onClick={() => setSelectedCompanyType('LLP')} />
                <input type="button" id="opc" name="companyType" value="OPC" className={`h6 ${styles.button} ${selectedCompanyType === 'OPC' ? `${styles.clikedbtn}` : ``}`} style={{ marginRight: '10px' }} onClick={() => setSelectedCompanyType('OPC')} />
                <input type="button" id="section8" name="companyType" value="Section 8" className={`h6 ${styles.button} ${selectedCompanyType === 'Section 8' ? `${styles.clikedbtn}` : ``}`} style={{ marginRight: '10px' }} onClick={() => setSelectedCompanyType('Section 8')} />
              </div>

              <InputField
                placeholder="Enter your company name"
                onChange={handleChange}
                lblname="Company Name"
                name="company_name"
                value={formdata.company_name}
                manadatory="*"
                maxLength={100}
              />
              <InputField
                placeholder="Enter Objective"
                onChange={handleChange}
                lblname="Objective"
                name="Objective"
                value={formdata.Objective}
                manadatory="*"
                maxLength={100}
              />
            </>
          )}

          {formfields.map((formfield) => (
            <InputType
              key={"k" + formfield.id}
              labelname={formfield.labelname}
              name={formfield.name}
              type={formfield.type}
              placeholder={formfield.placeholder}
              value={formdata[formfield.name]}
              mandatory={formfield.mandatory}
              onChange={handleChange}
              disabled={
                formfield.name === "invest_now_email" && GST_Radio
                  ? false
                  : fieldDisable
              }
              validationmsg={formfield.validationmsg}
              isNameNull={formfield.name === "name" && isNameNull}
              isValidPIN={formfield.name === "pin_code" && isValidPIN}
              isValidEmail={formfield.name === "email" && isValidEmail}
              isValidMobile={formfield.name === "mobile" && isValidMobile}
              isValidPAN={formfield.name === "pan" && isValidPAN}
              isProfessionNull={
                formfield.name === "profession" && isProfessionNull
              }
              mailList={mailList}
            />
          ))}

          <>
            {formdata.category === "GST" || formdata.category === "Both" ? (
              <>
                {/* <InputField lblname='GSTIN' color='black' placeholder='Enter GST number' name='gstin' value={formdata.gstin} onChange={handleChange} manadatory={"*"} maxLength={15} />
                <InputField lblname='GSTIN Name' color='black' placeholder='Enter GSTIN name' name='gstinName' value={formdata.gstinName} onChange={handleChange} manadatory={"*"} />
                <InputField lblname='GSTIN Address' color='black' placeholder='Enter GSTIN address' name='gstinAddress' value={formdata.gstinAddress} onChange={handleChange} /> */}

                <InputField
                  placeholder="Enter your GSTIN"
                  onChange={handleChange}
                  lblname="GSTIN"
                  name="gstin"
                  value={formdata.gstin}
                  maxLength={15}
                  manadatory={"*"}
                  validationmsg={GSTINValidation}
                />
                <InputField
                  placeholder="Enter your GSTIN name"
                  onChange={handleChange}
                  lblname="GSTIN Name"
                  name="gstinname"
                  value={formdata.gstinname}
                  manadatory={"*"}
                  maxLength={100}
                />
                <InputField
                  placeholder="Enter your GSTIN address"
                  onChange={handleChange}
                  lblname="GSTIN Address"
                  name="gstinaddress"
                  value={formdata.gstinaddress}
                  manadatory={"*"}
                  maxLength={100}
                />
              </>
            ) : (
              <></>
            )}
          </>
          {formdata.category === "MCA" && (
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
                  <p>
                    <span style={{ fontWeight: "bold", color: "#000" }}>
                      Director
                    </span>{" "}
                    {index + 1}
                  </p>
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
                        style={{ width: "26%" }}
                      />
                    </div>
                    <div className="col">
                      <InputField
                        lblname="DIN"
                        placeholder="Enter Your Din"
                        value={director.din}
                        name="din"
                        onChange={(e) => handleInputChange(index, e)}
                        style={{ width: "15%", paddingLeft: "10px" }}
                      />
                    </div>
                    <div className="col">
                      <InputField
                        lblname="Mobile no"
                        placeholder="Enter Your Mobile No"
                        value={director.mobile}
                        name="mobile"
                        onChange={(e) => handleInputChange(index, e)}
                        style={{ width: "50%", paddingLeft: "25px" }}
                      />
                    </div>
                     
                  </div>
                  
                  <div className="col" style={{ paddingLeft: "0px" }}>
                       <InputField lblname="Email" placeholder="Enter Your Email " value={director.email} name="email" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                  <div className="col" style={{ paddingLeft: "0px" }}>
                       <InputField lblname="DOB" input type= "date" placeholder="Enter Your DOB " value={director.dob} name="dob" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                       <div className="col"  style={{ paddingLeft: "0px" }}>
                       <InputField lblname="Address" placeholder="Enter Your Address " value={director.address} name="address" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                       <div className="col"  style={{ paddingLeft: "0px" }}>
                       <InputField lblname="Pin code" placeholder="Enter Your PINCode " value={director.pincode} name="pincode" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                       <div className="col"  style={{ paddingLeft: "0px" }}>
                       <InputField lblname="State" placeholder="Enter Your State " value={director.state} name="state" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                       <div className="col"  style={{ paddingLeft: "0px" }}>
                       <InputField lblname="Residentital Status" placeholder="Enter Your R-status " value={director.rstatus} name="rstatus" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                       <div className="col"  style={{ paddingLeft: "0px" }}>
                       <InputField lblname="InvestNow Email" placeholder="Enter Your I-Email " value={director.inowemail} name="inowemail" onChange={(e) => handleInputChange(index, e)} />
                       </div>
                  {directorPANError && <p style={{ color: 'red' }}>Director PANs must be unique</p>}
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
                      <button
                        className="button"
                        onClick={() => startEditing(index)}
                      >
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
          )}

          <div className={styles.btn_submit}>
            {SUbmitbtn ? null : <>
              {
                formdata.category === "MCA" ? <>
                  <button className="button" onClick={handleMcasubmit}>SUBMIT</button>
                </> : <>
                  <button type="submit" onClick={handleSubmit}>SUBMIT</button>
                </>
              }
            </>


            }
          </div>

          {/* </form> */}
        </div>
      </div>
    </div>
  );
};

export default URegistration;

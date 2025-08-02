import React, { useMemo } from 'react'

function McaTableRow({ mcaData, GOTO, selectedCompanyType }) {

    if (!mcaData) {
        return
    }
    console.log(mcaData, selectedCompanyType );
    return (

        Object.keys(mcaData).length > 0 ?
        Object.keys(mcaData).map((key, index) => {
            return (
                <tr key={index}>
                    <td className="text-black">{key}</td>
                    {mcaData[key].map((item, itemIndex) => (
                        <td
                            key={itemIndex}
                            className="text-center"
                            onClick={() => GOTO("GSTR1FD", item.formtype)}
                            style={{ cursor: "pointer" }}
                        >
                            <div
                                style={{
                                    display: "flex",
                                    justifyContent: "space-evenly"
                                }}
                            >
                                <span className="text-success">{item.filed}</span>
                                <span className="text-danger">{item.notfiled}</span>
                            </div>
                        </td>
                    ))}
                </tr>
            );
        }):<p>No Data </p>
    )

}

export default McaTableRow
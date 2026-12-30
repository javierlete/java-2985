import { useParams } from "react-router";
import api from "../api";
import { useEffect, useState } from "react";

export function Venta() {
    const [venta, setVenta] = useState({});
    const { id } = useParams();

    useEffect(() => {
        api.get('/usuarios/ventas/' + id).then(respuesta => {
            console.log(respuesta.data);
            setVenta(respuesta.data);
        });
    }, []);

    return <div className="row">
        <div className="col">
            <div className="card h-100">
                <div className="card-body">
                    <h5 className="card-title">{venta?.cliente?.nombre} {venta?.cliente?.apellidos}</h5>
                    <p className="card-text">ID DE LA VENTA {venta?.id}</p>
                    <p className="card-text">{venta?.fecha}</p>
                </div>
                <div className="card-footer">
                    <small className="text-body-secondary">{venta?.cliente?.nif}</small>
                </div>
            </div>
        </div>
        <div className="col">
            <div className="card h-100">
                <img src={`http://localhost:8080/fotos/${venta?.vehiculo?.id}.jpg`} className="card-img-top" alt="..." />
                <div className="card-body">
                    <h5 className="card-title">{venta?.vehiculo?.matricula}</h5>
                    <p className="card-text">{venta?.vehiculo?.marca} {venta?.vehiculo?.modelo}</p>
                </div>
                <div className="card-footer">
                    <small className="text-body-secondary">{venta?.vehiculo?.estado}</small>
                </div>
            </div>
        </div>
    </div>
}
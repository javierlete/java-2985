import { useEffect, useState } from "react";
import { useNavigate, useOutletContext } from "react-router";
import api from "../api";

export function Listado() {
    const [vehiculos, setVehiculos] = useState([]);
    const { marca } = useOutletContext();
    const navigate = useNavigate();

    useEffect(() => {
        (async () => {
            const params = { texto: marca };
            const respuesta = await (marca ? api.get('/vehiculos/buscar/marca', { params }) :
                api.get('/vehiculos'));
            setVehiculos(respuesta.data);
        })();
    }, [marca]);

    function comprar(idVehiculo) {
        api.post(`/usuarios/vehiculos/${idVehiculo}/comprar`)
            .then(respuesta => {
                console.log(respuesta.data);
                navigate('/venta/' + respuesta.data.id);
            });
    }

    return <div className="row row-cols-1 row-cols-md-3 g-4">
        {vehiculos.map(v => <div key={v.id} className="col">
            <div className="card h-100">
                <img src={`http://localhost:8080/fotos/${v.id}.jpg`} className="card-img-top" alt="..." />
                <div className="card-body">
                    <h5 className="card-title">{v.matricula}</h5>
                    <p className="card-text">{v.marca} {v.modelo}</p>
                    <p className="card-text d-flex justify-content-between">
                        <button className="btn btn-primary">Alquilar</button>
                        <button onClick={() => comprar(v.id)} className="btn btn-primary">Comprar</button>
                    </p>
                </div>
                <div className="card-footer">
                    <small className="text-body-secondary">{v.estado}</small>
                </div>
            </div>
        </div>)}
    </div>;
}
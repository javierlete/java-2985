import { useState, useEffect } from "react";
import { useOutletContext } from "react-router";

export function Listado() {
    const [vehiculos, setVehiculos] = useState([]);
    const { marca } = useOutletContext();

    useEffect(() => {
        (async () => {
            const url = marca ? 'http://localhost:8080/api/v1/vehiculos/buscar/marca?texto=' + marca
                : 'http://localhost:8080/api/v1/vehiculos';

            const respuesta = await fetch(url);
            setVehiculos(await respuesta.json());
        })();
    }, [marca]);

    return <div className="row row-cols-1 row-cols-md-3 g-4">
        {vehiculos.map(v => <div key={v.id} className="col">
            <div className="card h-100">
                <img src={`http://localhost:8080/fotos/${v.id}.jpg`} className="card-img-top" alt="..." />
                <div className="card-body">
                    <h5 className="card-title">{v.matricula}</h5>
                    <p className="card-text">{v.marca} {v.modelo}</p>
                </div>
                <div className="card-footer">
                    <small className="text-body-secondary">{v.estado}</small>
                </div>
            </div>
        </div>)}
    </div>;
}
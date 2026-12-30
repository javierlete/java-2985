import { Listado } from "./Outlet/Listado";
import { Login } from "./Outlet/Login";
import { createBrowserRouter } from "react-router";
import App from "./App";
import { Venta } from "./Outlet/Venta";

export const router = createBrowserRouter([
  {
    path: "/",
    Component: App,
    children: [
      {
        index: true,
        Component: Listado,
      },
      {
        path: "login",
        Component: Login,
      },
      {
        path: "venta/:id",
        Component: Venta,
      },
    ],
  },
]);
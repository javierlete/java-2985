new DataTable('#' + id, {
    processing: true,
    serverSide: true,
    ajax: {
        url: urlbase + '/' + tabla,

        data: function(d) {
            console.log(d);

            let params = {
                page: Math.floor(d.start / d.length),
                size: d.length
            };

            // Traduce el ordenamiento de columnas
            if (d.order && d.order.length > 0) {
                let colIndex = d.order[0].column;
                let colName = d.columns[colIndex].data;
                let dir = d.order[0].dir;
                params.sort = colName + ',' + dir;
            }

            console.log(params);

            return params;
        },
        // 2. Traduce respuesta de Spring Data REST -> DataTables
        dataSrc: {
            data: '_embedded.' + tabla,
            recordsTotal: 'page.totalElements',
            recordsFiltered: 'page.totalElements'
        }
    },
    columns: columnas
});
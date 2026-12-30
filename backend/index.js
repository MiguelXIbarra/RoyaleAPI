   const express = require('express');
   const axios = require('axios');
   const app = express();
   const PORT = process.env.PORT || 3000;

   // Coloca tu token actual de Supercell (o crearemos uno nuevo con la IP de Render)
   const SUPERCELL_TOKEN = process.env.SUPERCELL_TOKEN || "Bearer TU_TOKEN_SUPERCELL";

   app.use(express.json());

   // Endpoint para ver la IP fija del servidor en la nube
   app.get('/ip', async (req, res) => {
       try {
           const response = await axios.get('https://api.ipify.org?format=json');
           res.json({ ip: response.data.ip });
       } catch (err) {
           res.status(500).json({ error: err.message });
       }
   });

   // Proxy comodín para la API de Clash Royale
   app.use('/v1', async (req, res) => {
       try {
           const url = `https://api.clashroyale.com/v1${req.url}`;
           const response = await axios({
               method: req.method,
               url: url,
               headers: {
                   'Authorization': SUPERCELL_TOKEN,
                   'Accept': 'application/json'
               },
               data: req.body
           });
           res.status(response.status).json(response.data);
       } catch (error) {
           const status = error.response ? error.response.status : 500;
           const data = error.response ? error.response.data : { error: error.message };
           res.status(status).json(data);
       }
   });

   app.listen(PORT, () => {
       console.log(`Servidor iniciado en puerto ${PORT}`);
   });
   
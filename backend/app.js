const dotenv = require("dotenv")
dotenv.config();
const express = require("express");
const app = express();
const cookieParser = require("cookie-parser");
const cors = require("cors")
const connectToMongo = require("./db/db");




connectToMongo();


app.use(cors());
app.use(express.json());
app.use(express.urlencoded({extended : true}));
app.use(cookieParser());

app.get("/" , (req,res) =>{
    res.send("hello world");
})







// Job Corn to generate slots everyday at midnight
// jobCorn.slotSchedulerJob();






module.exports = app;
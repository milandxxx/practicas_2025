from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware

app = FastAPI()

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.get("/")
def root():
    return {"status": "backend running"}
from pydantic import BaseModel

class LoginData(BaseModel):
    username: str
    password: str

@app.post("/login")
def login(data: LoginData):
    if data.username == "admin" and data.password == "admin123":
        return {"token": "fake-jwt-token", "role": "admin"}
    if data.username == "vendedor" and data.password == "1234":
        return {"token": "fake-jwt-token", "role": "vendedor"}
    return {"error": "Credenciales inválidas"}

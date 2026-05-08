import socket , time , random
from datetime import datetime

HOST = ''
PORT = 9999

c = socket.socket()
c.connect((HOST  , PORT))

while True:

    local = time.time() + random.uniform(-5 , +5)

    c.send(str(local).encode())

    diff = float(c.recv(1024).decode())

    adj = local + diff

    print(f"Local Time : " , datetime.fromtimestamp(local).strftime("%H:%M:%S"))
    print(f"Adjusted Time : " , datetime.fromtimestamp(adj).strftime("%H:%M:%S"))

    time.sleep(5)
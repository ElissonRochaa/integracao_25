from flask import Flask, jsonify
import random

app = Flask(__name__)

@app.route('/minhanota', methods=['GET'])
def minha_nota():
    nota = round(random.uniform(0, 10), 2)  # gera número entre 0 e 10 com 2 casas decimais
    return jsonify({"nota": nota})

if __name__ == '__main__':
    app.run(host='172.16.27.22')

import grpc
import notas_pb2
import notas_pb2_grpc

def run():
    channel = grpc.insecure_channel('172.16.27.89:50051')
    stub = notas_pb2_grpc.NotasServiceStub(channel)

    nome = input("Digite o nome do aluno: ")
    response = stub.GetNota(notas_pb2.AlunoRequest(nome=nome))
    print(f"Aluno: {response.nome}, Nota: {response.nota}")

if __name__ == "__main__":
    run()

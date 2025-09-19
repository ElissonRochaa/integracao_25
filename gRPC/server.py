import grpc
from concurrent import futures
import notas_pb2
import notas_pb2_grpc
import random

class NotasServiceServicer(notas_pb2_grpc.NotasServiceServicer):
    def GetNota(self, request, context):
        nota = round(random.uniform(0, 10), 2)
        print(request.nome, nota)
        return notas_pb2.NotaResponse(nome=request.nome, nota=nota)

def serve():
    server = grpc.server(futures.ThreadPoolExecutor(max_workers=10))
    notas_pb2_grpc.add_NotasServiceServicer_to_server(NotasServiceServicer(), server)
    server.add_insecure_port('[::]:50051')
    server.start()
    print("Servidor gRPC rodando na porta 50051")
    server.wait_for_termination()

if __name__ == "__main__":
    serve()

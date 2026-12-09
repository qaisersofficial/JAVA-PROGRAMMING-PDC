import mpi.*;

public class scatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int unitSize = 4;
        int root = 0;
        int send_buffer[];
        send_buffer = new int[size];
        if (rank == root) {
            send_buffer[0] = 10;
            send_buffer[1] = 20;
            send_buffer[2] = 30;
            send_buffer[3] = 40;
        }
        int recieve_buffer[] = new int[1];
        int new_recieve_buffer[] = new int[unitSize];

        MPI.COMM_WORLD.Scatter(send_buffer, 0, 1, MPI.INT, recieve_buffer, 0, 1, MPI.INT, root);

        System.out.println("process " + rank + " has data: " + recieve_buffer[0]);

        // NEW: every process doubles its own received value
        recieve_buffer[0] = recieve_buffer[0] * 2;
        System.out.println("process " + rank + " doubled its data to: " + recieve_buffer[0]);

        // Gather now sends the doubled values
        MPI.COMM_WORLD.Gather(recieve_buffer, 0, 1, MPI.INT, new_recieve_buffer, 0, 1, MPI.INT, root);

        if (rank == root) {
            System.out.println("After gather data: ");
            for (int i = 0; i < unitSize; i++) {
                System.out.print(new_recieve_buffer[i] + " ");
            }
            System.out.println();
        }
        MPI.Finalize();
    }
}
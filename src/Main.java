/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

import dataStructures.*;
import railway.exceptions.*;
import railway.*;

import java.io.*;
import java.util.Scanner;

public class Main {

    private static final String INSERT_LINE =           "IL";
    private static final String REMOVE_LINE =           "RL";
    private static final String INSERT_TRAIN =          "IH";
    private static final String REMOVE_TRAIN =          "RH";
    private static final String LIST_TRAINS =           "CH";
    private static final String BEST_TRAIN =            "MH";
    private static final String LIST_STATIONS =         "CL";
    private static final String TERMINATE_APP =         "TA";
    private static final String LIST_STATION_LINES =    "CE";
    private static final String LIST_STATION_TRAINS =   "LC";

    // Success messages
    private static final String INSERT_LINE_SUCCESS =       "Inserção de linha com sucesso.";
    private static final String REMOVE_LINE_SUCCESS =       "Remoção de linha com sucesso.";
    private static final String INSERT_TRAIN_SUCCESS =      "Criação de horário com sucesso.";
    private static final String REMOVE_TRAIN_SUCCESS =      "Remoção de horário com sucesso.";
    private static final String TERMINATE_APP_MSG =         "Aplicação terminada.";
    private static final String WRITE_STOP =                "%s %02d:%02d\n";
    private static final String WRITE_TRAIN =               "Comboio %d %02d:%02d\n";

    // Failure messages
    private static final String STATION_NOT_FOUND =         "Estação inexistente.";
    private static final String LINE_EXISTS =               "Linha existente.";
    private static final String LINE_NOT_FOUND =            "Linha inexistente.";
    private static final String TRAIN_INVALID =             "Horário inválido.";
    private static final String TRAIN_NOT_FOUND =           "Horário inexistente.";
    private static final String DEPART_STATION_NOT_FOUND =  "Estação de partida inexistente.";
    private static final String ROUT_FAIL =                 "Percurso impossível.";
    private static final String SAVE_FAIL =                 "Issue in writing...";

    private static final String DATA_FILE = "stored_network.dat";

    /**
     * Main method that handles user input and processes commands for the railway network.
     *
     * @param args command line arguments (not used).
     */
    public static void main(String[] args){
        RailwayNetwork network = load();
        Scanner in = new Scanner(System.in);
        String cmd = "";

        do {
            cmd = in.next().toUpperCase();
            switch (cmd) {
                case INSERT_LINE:
                    insertLine(in, network);
                    break;
                case REMOVE_LINE:
                    removeLine(in, network);
                    break;
                case INSERT_TRAIN:
                    insertTrain(in, network);
                    break;
                case REMOVE_TRAIN:
                    removeTrain(in, network);
                    break;
                case LIST_TRAINS:
                    listLineTrains(in, network);
                    break;
                case BEST_TRAIN:
                    bestTrain(in, network);
                    break;
                case LIST_STATIONS:
                    listLineStations(in, network);
                    break;
                case LIST_STATION_LINES:
                    listStationLines(in,network);
                    break;
                case LIST_STATION_TRAINS:
                    listStationTrains(in, network);
                    break;
                case TERMINATE_APP:
                    System.out.println(TERMINATE_APP_MSG);
                    break;
                default:
                    break;
            }
        } while (!cmd.equals(TERMINATE_APP));
        save(network);
    }

    /**
     * Inserts a new line with associated stations into the railway network.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void insertLine(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        List<String> stations = new DoubleList<>();
        String station = in.nextLine();
        while(!station.isEmpty()){
            stations.addLast(station);
            station = in.nextLine();
        }
        try {
            network.addLine(lineName, stations);
            System.out.println(INSERT_LINE_SUCCESS);
        } catch (LineAlreadyExistsException e) {
            System.out.println(LINE_EXISTS);
        }
    }

    /**
     * Removes a specified line from the railway network.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void removeLine(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        try {
            network.removeLine(lineName);
            System.out.println(REMOVE_LINE_SUCCESS);
        } catch (LineNotFoundException e) {
            System.out.println(LINE_NOT_FOUND);
        }
    }

    /**
     * Inserts a train with stops for a specific line in the railway network.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void insertTrain(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        int trainNumber = in.nextInt();
        in.nextLine();

        List<Entry<String,Time>> stops = new DoubleList<>();
        String stop = in.nextLine().trim();
        while(!stop.isEmpty()){
            int lastSpaceIndex = stop.lastIndexOf(" ");
            Time time = new TimeClass(stop.substring(lastSpaceIndex + 1));
            Entry<String,Time> entry = new EntryClass<>(stop.substring(0, lastSpaceIndex),time);
            stops.addLast(entry);
            stop = in.nextLine();
        }

        try {
            network.addLineTrain(lineName, trainNumber, stops);
            System.out.println(INSERT_TRAIN_SUCCESS);
        } catch (DepartureStationNotFoundException | InvalidTrainException e) {
            System.out.println(TRAIN_INVALID);
        } catch (LineNotFoundException e) {
            System.out.println(LINE_NOT_FOUND);
        }
    }

    /**
     * Removes a specific train based on the line name and departure stop.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void removeTrain(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        String departureStop = in.nextLine().trim(); // station and time
        int lastSpaceIndex = departureStop.lastIndexOf(" ");
        Time time = new TimeClass(departureStop.substring(lastSpaceIndex + 1));
        String stationName = departureStop.substring(0, lastSpaceIndex);
        try {
            network.removeLineTrain(lineName, stationName,time);
            System.out.println(REMOVE_TRAIN_SUCCESS);
        } catch (TrainNotFoundException e) {
            System.out.println(TRAIN_NOT_FOUND);
        } catch (LineNotFoundException e) {
            System.out.println(LINE_NOT_FOUND);
        }
    }

    /**
     * Lists all trains for a specific line starting from a departure station.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void listLineTrains(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        String departureStation = in.nextLine();
        try {
            Iterator<Entry<Time, TrainInfo>> it = network.getLineTrains(lineName, departureStation);
            while (it.hasNext()) {
                TrainInfo train = it.next().getValue();
                printTrain(train);
            }
        } catch (LineNotFoundException e) {
            System.out.println(LINE_NOT_FOUND);
        } catch (DepartureStationNotFoundException e) {
            System.out.println(DEPART_STATION_NOT_FOUND);
        }
    }

    /**
     * Finds and displays the best train based on departure and destination stations and expected arrival time.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void bestTrain(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        String departureStation = in.nextLine();
        String destinationStation = in.nextLine();
        String expectedArrivalTime = in.nextLine();

        try {
            TrainInfo train = network.getBestLineTrain(lineName, departureStation,
                    destinationStation, expectedArrivalTime);
            printTrain(train);
        } catch (LineNotFoundException e) {
            System.out.println(LINE_NOT_FOUND);
        } catch (DepartureStationNotFoundException e) {
            System.out.println(DEPART_STATION_NOT_FOUND);
        } catch (RouteImpossibleException e) {
            System.out.println(ROUT_FAIL);
        }
    }

    /**
     * Lists all stations associated with a specific line.
     *
     * @param in      Scanner object to read user input.
     * @param network RailwayNetwork object to manage the railway system.
     */
    private static void listLineStations(Scanner in, RailwayNetwork network) {
        String lineName = in.nextLine().toLowerCase().trim();
        try {
            Iterator<StationInfo> it = network.lineStations(lineName);
            while (it.hasNext()) {
                System.out.println(it.next().getName());
            }
        } catch (LineNotFoundException e) {
            System.out.println(LINE_NOT_FOUND);
        }
    }

    /**
     * Lists all lines associated with a specified station.
     *
     * @param in       A Scanner object for reading user input.
     * @param network  RailwayNetwork object to manage the railway system.
     */
    private static void listStationLines(Scanner in, RailwayNetwork network){
        String stationName = in.nextLine().toLowerCase().trim();
        try{
            Iterator<Entry<String,String>> it = network.getStationLines(stationName);
            while (it.hasNext()){
                System.out.println(it.next().getKey());
            }
        }catch (StationNotFoundException | LineNotFoundException e){
            System.out.println(STATION_NOT_FOUND);
        }
    }

    /**
     * Lists all trains that pass through a specified station.
     *
     * @param in       A Scanner object for reading user input.
     * @param network  RailwayNetwork object to manage the railway system.
     */
    private static void listStationTrains(Scanner in, RailwayNetwork network){
        String stationName = in.nextLine().toLowerCase().trim();
        try{
            Iterator<Entry<StopInfo, StopInfo>> entryIt = network.getStationTrains(stationName);
            while (entryIt.hasNext()){
                Entry<StopInfo, StopInfo> entry = entryIt.next();
                StopInfo stop = entry.getKey();
                Time time = stop.getTime();
                int trainNumber = stop.getTrainNumber();
                System.out.printf(WRITE_TRAIN,trainNumber,time.getHour(),time.getMin());
            }
        }catch (StationNotFoundException e){
            System.out.println(STATION_NOT_FOUND);
        }
    }

    /**
     * Prints the details of a given train including each stop's station name and time.
     *
     * @param train Schedule object to print.
     */
    private static void printTrain(TrainInfo train) {
        System.out.println(train.getNumber());
        Iterator<StopInfo> it = train.getTimeTable();
        while (it.hasNext()) {
            StopInfo stop = it.next();
            System.out.printf(WRITE_STOP, stop.getStation().getName(),
                    stop.getTime().getHour(), stop.getTime().getMin());
        }
    }

    /**
     * Saves the current state of the railway network to a file.
     *
     * @param network RailwayNetwork object to save.
     */
    private static void save(RailwayNetwork network) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE));
            // Save network object to file
            oos.writeObject(network);
            oos.flush();
            oos.close();
        } catch (IOException e) {
            System.out.println(SAVE_FAIL);
        }
    }

    /**
     * Loads the railway network state from a file, or creates a new instance if loading fails.
     *
     * @return a RailwayNetwork object representing the railway network.
     */
    private static RailwayNetwork load() {
        try {
            ObjectInputStream file = new ObjectInputStream(new FileInputStream(DATA_FILE));
            RailwayNetwork network = (RailwayNetwork) file.readObject();
            file.close();
            return network;
        } catch (IOException | ClassNotFoundException e) {
            // Empty/non-existent file, problems with serialization or class mismatch
            return new RailwayNetworkClass(); // Create a new object if loading fails
        }
    }

}

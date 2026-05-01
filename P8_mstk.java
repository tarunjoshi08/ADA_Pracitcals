/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarun_240760107186;

import java.util.*;
class Edge implements Comparable<Edge> {
    int src, dest, weight;

    public int compareTo(Edge compareEdge) {
        return this.weight - compareEdge.weight;
    }
}

class Subset {
    int parent, rank;
}




/**
 *
 * @author nikunjjoshi
 */
public class P8_mstk {
    
    int V, E;
    Edge[] edges;

    // ✅ Constructor name fixed
    P8_mstk(int v, int e) {
        V = v;
        E = e;
        edges = new Edge[E];
        for (int i = 0; i < e; i++)
            edges[i] = new Edge();
    }

    // Find (Path Compression)
    int find(Subset[] subsets, int i) {
        if (subsets[i].parent != i)
            subsets[i].parent = find(subsets, subsets[i].parent);
        return subsets[i].parent;
    }

    // Union (By Rank)
    void union(Subset[] subsets, int x, int y) {
        int rootX = find(subsets, x);
        int rootY = find(subsets, y);

        if (subsets[rootX].rank < subsets[rootY].rank)
            subsets[rootX].parent = rootY;
        else if (subsets[rootX].rank > subsets[rootY].rank)
            subsets[rootY].parent = rootX;
        else {
            subsets[rootY].parent = rootX;
            subsets[rootX].rank++;
        }
    }

    // Kruskal Algorithm
    void kruskalMST() {

        Edge[] result = new Edge[V];

        for (int i = 0; i < V; i++)
            result[i] = new Edge();

        Arrays.sort(edges);

        Subset[] subsets = new Subset[V];
        for (int i = 0; i < V; i++) {
            subsets[i] = new Subset();
            subsets[i].parent = i;
            subsets[i].rank = 0;
        }

        int e = 0, i = 0;

        while (e < V - 1 && i < E) {
            Edge nextEdge = edges[i++];

            int x = find(subsets, nextEdge.src);
            int y = find(subsets, nextEdge.dest);

            if (x != y) {
                result[e++] = nextEdge;
                union(subsets, x, y);
            }
        }

        System.out.println("Edge \tWeight");
        for (i = 0; i < e; i++)
            System.out.println(result[i].src + " - " + result[i].dest + "\t" + result[i].weight);
    }

    
    
            

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int V = 4;
        int E = 5;

        // ✅ Object creation fixed
        P8_mstk graph = new P8_mstk(V, E);

        // Add edges
        graph.edges[0].src = 0; graph.edges[0].dest = 1; graph.edges[0].weight = 10;
        graph.edges[1].src = 0; graph.edges[1].dest = 2; graph.edges[1].weight = 6;
        graph.edges[2].src = 0; graph.edges[2].dest = 3; graph.edges[2].weight = 5;
        graph.edges[3].src = 1; graph.edges[3].dest = 3; graph.edges[3].weight = 15;
        graph.edges[4].src = 2; graph.edges[4].dest = 3; graph.edges[4].weight = 4;

        long startTime = System.nanoTime();

        graph.kruskalMST();

        long endTime = System.nanoTime();

        long duration = endTime - startTime;

        System.out.println("Execution Time: " + duration + " nanoseconds");
        System.out.println("Execution Time: " + (duration / 1_000_000) + " milliseconds");
        
        
    }
    
}

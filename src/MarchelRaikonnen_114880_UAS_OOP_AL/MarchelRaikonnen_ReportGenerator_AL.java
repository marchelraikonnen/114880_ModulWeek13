package MarchelRaikonnen_114880_UAS_OOP_AL;

import java.util.*;

public class MarchelRaikonnen_ReportGenerator_AL {
    private MarchelRaikonnen_Transaction_AL tx;

    public MarchelRaikonnen_ReportGenerator_AL(MarchelRaikonnen_Transaction_AL tx) {
        this.tx = tx;
    }

    public String generateSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("TOTAL REVENUE: ").append(tx.getTotalRevenue()).append("\n");
        sb.append("SOLD PER CATEGORY:\n");
        for (Map.Entry<String,Integer> e : tx.getSoldPerCategory().entrySet()) {
            sb.append("- ").append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        }
        sb.append("TRANSACTIONS:\n");
        for (String t : tx.getTransactionLog()) sb.append(t).append("\n");
        return sb.toString();
    }
}


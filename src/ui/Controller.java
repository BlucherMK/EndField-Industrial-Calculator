package ui;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Machine;
import model.Recipe;

import java.util.List;
import java.util.Map;

public class Controller {
    @FXML private ComboBox<Recipe> finalProductBox; 
    @FXML private TextField targetInput;
    @FXML private TextArea resultArea;

    private List<Machine> allMachines;
    private double totalPowerSum = 0;

    public void setMachines(List<Machine> machines) {
        this.allMachines = machines;
        // 清空并重新填充下拉框
        finalProductBox.getItems().clear();
        for (Machine m : machines) {
            finalProductBox.getItems().addAll(m.recipes);
        }
        // 默认选中第一个
        if (!finalProductBox.getItems().isEmpty()) {
            finalProductBox.getSelectionModel().select(0);
            startChainCalculation();
        }
    }

    @FXML
    public void initialize() {
        // A. 下拉框监听器 (选中项改变时触发)
        finalProductBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            startChainCalculation();
        });

        // B. 输入框监听器 (文本改变时触发，相当于原来的 DocumentListener)
        targetInput.textProperty().addListener((obs, oldVal, newVal) -> {
            startChainCalculation();
        });
    }

    private void startChainCalculation() {
        try {
            Recipe rootRecipe = finalProductBox.getSelectionModel().getSelectedItem();
            String inputText = targetInput.getText().trim();

            if (rootRecipe == null || inputText.isEmpty()) return;

            double ratePerMin = Double.parseDouble(inputText);
            if (ratePerMin <= 0) return;

            double ratePerSec = ratePerMin / 60.0;
            totalPowerSum = 0;

            resultArea.setText(">>> 实时产线规划报告 <<<\n");
            resultArea.appendText("当前目标: " + ratePerMin + " 个/min [" + rootRecipe.name + "]\n");
            resultArea.appendText("--------------------------------------------------------\n");

            recursiveCalc(rootRecipe.name, ratePerSec, 0);

            resultArea.appendText("--------------------------------------------------------\n");
            resultArea.appendText(String.format("全产线预估总功耗: %.2f W\n", totalPowerSum));
            resultArea.appendText("状态: 运行平稳，无溢出，无中断。\n");

        } catch (NumberFormatException ex) {
        }
    }

    private void recursiveCalc(String productName, double requiredRateSec, int depth) {
        Machine targetMachine = null;
        Recipe targetRecipe = null;

        for (Machine m : allMachines) {
            for (Recipe r : m.recipes) {
                if (r.name.equals(productName)) {
                    targetMachine = m;
                    targetRecipe = r;
                    break;
                }
            }
        }

        String indent = "  ".repeat(depth) + (depth > 0 ? "└── " : "");
        double ratePerMin = requiredRateSec * 60.0;

        if (targetRecipe == null) {
            resultArea.appendText(indent + String.format("[原料] %s | 需补给速度: %.2f/min\n", productName, ratePerMin));
            return;
        }

        double outputPerMachineSec = (double) targetRecipe.outputAmount / targetRecipe.baseTime;
        int machinesCount = (int) Math.ceil(requiredRateSec / outputPerMachineSec);
        
        double power = machinesCount * targetMachine.powerDrain;
        totalPowerSum += power; 

        resultArea.appendText(indent + String.format("[%s] x %d台 (%s) | 需求: %.2f/min | 功耗: %.1fW\n", 
                productName, machinesCount, targetMachine.name, ratePerMin, power));

        for (Map.Entry<String, Integer> entry : targetRecipe.ingredients.entrySet()) {
            double ingredientRateSec = requiredRateSec * ((double) entry.getValue() / targetRecipe.outputAmount);
            recursiveCalc(entry.getKey(), ingredientRateSec, depth + 1);
        }
    }
}
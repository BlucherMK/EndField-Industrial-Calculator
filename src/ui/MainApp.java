package ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;
import model.*;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/resources/calculator.fxml"));
        Parent root = loader.load();

        Controller controller = loader.getController();

        List<Machine> data = initIndustrialData();
        controller.setMachines(data);

        Scene scene = new Scene(root);
        try {
            String css = getClass().getResource("/resources/style.css").toExternalForm();
            scene.getStylesheets().add(css);
        } catch (Exception e) {
            System.out.println("警告：未找到 CSS 文件，将使用默认样式运行。");
        }

        primaryStage.setTitle("终末地工业产线分析仪 v1.0");
        primaryStage.setScene(scene);
        
        
        primaryStage.show();
    }

    private List<Machine> initIndustrialData() {
        List<Machine> machines = new ArrayList<>();

        Machine refiningFurnace = new Machine("精炼炉", 128.0);

        refiningFurnace.addRecipe(new Recipe("晶体外壳", 2.0, 1) {{ addIngredient("源矿", 1); }});
        refiningFurnace.addRecipe(new Recipe("紫晶纤维", 2.0, 1) {{ addIngredient("紫晶矿", 1); }});
        refiningFurnace.addRecipe(new Recipe("蓝铁块", 2.0, 1) {{ addIngredient("蓝铁矿", 1); }});
        refiningFurnace.addRecipe(new Recipe("密制晶体", 2.0, 1) {{ addIngredient("致密晶体粉末", 1); }});
        refiningFurnace.addRecipe(new Recipe("钢块", 2.0, 1) {{ addIngredient("致密蓝铁粉末", 1); }});
        refiningFurnace.addRecipe(new Recipe("高晶纤维", 2.0, 1) {{ addIngredient("高精粉末", 1); }});
        refiningFurnace.addRecipe(new Recipe("稳定碳块", 2.0, 1) {{ addIngredient("致密碳粉末", 1); }});
        refiningFurnace.addRecipe(new Recipe("致密晶体粉末", 2.0, 1) {{ addIngredient("致密源石粉末", 1); }});
        refiningFurnace.addRecipe(new Recipe("碳块", 2.0, 2) {{ addIngredient("2荞花/2柑实/2砂叶/1芽针", 1); }});

        Machine crusher = new Machine("粉碎机", 64.0);
        
        Recipe gear = new Recipe("铁齿轮", 1.0, 1);
        gear.addIngredient("铁锭", 2);
        
        Recipe advComponent = new Recipe("高级零件", 5.0, 1);
        advComponent.addIngredient("铁齿轮", 2);
        advComponent.addIngredient("钢锭", 1);

        crusher.addRecipe(gear);
        crusher.addRecipe(advComponent);

        machines.add(refiningFurnace);
        machines.add(crusher);
        
        return machines;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
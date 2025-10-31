import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    
    public static void main(String[] args) {
        // Создаем три экземпляра класса GameProgress
        GameProgress progress1 = new GameProgress(100, 3, 5, 1250.5);
        GameProgress progress2 = new GameProgress(85, 2, 8, 2450.7);
        GameProgress progress3 = new GameProgress(60, 5, 12, 3890.2);
        
        // Сохраняем сериализованные объекты
        List<String> savedFiles = new ArrayList<>();
        savedFiles.add("savegames/save1.dat");
        savedFiles.add("savegames/save2.dat");
        savedFiles.add("savegames/save3.dat");
        
        saveGame(savedFiles.get(0), progress1);
        saveGame(savedFiles.get(1), progress2);
        saveGame(savedFiles.get(2), progress3);
        
        // Архивируем файлы
        String zipPath = "savegames/saves.zip";
        zipFiles(zipPath, savedFiles);
        
        // Удаляем исходные файлы
        deleteFiles(savedFiles);
        
        System.out.println("Операция завершена успешно!");
    }
    
    // Метод для сохранения игры
    public static void saveGame(String filePath, GameProgress progress) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(progress);
            System.out.println("Сохранение создано: " + filePath);
            
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении игры: " + e.getMessage());
        }
    }
    
    // Метод для архивации файлов
    public static void zipFiles(String zipPath, List<String> filesToZip) {
        try (FileOutputStream fos = new FileOutputStream(zipPath);
             ZipOutputStream zos = new ZipOutputStream(fos)) {
            
            for (String filePath : filesToZip) {
                File fileToZip = new File(filePath);
                if (fileToZip.exists()) {
                    try (FileInputStream fis = new FileInputStream(fileToZip)) {
                        // Создаем новую запись в архиве
                        ZipEntry zipEntry = new ZipEntry(fileToZip.getName());
                        zos.putNextEntry(zipEntry);
                        
                        // Читаем и записываем файл в архив
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            zos.write(buffer, 0, length);
                        }
                        
                        zos.closeEntry();
                        System.out.println("Файл добавлен в архив: " + filePath);
                        
                    } catch (IOException e) {
                        System.out.println("Ошибка при добавлении файла в архив: " + filePath + " - " + e.getMessage());
                    }
                } else {
                    System.out.println("Файл не найден: " + filePath);
                }
            }
            
        } catch (IOException e) {
            System.out.println("Ошибка при создании архива: " + e.getMessage());
        }
    }
    
    // Метод для удаления файлов
    public static void deleteFiles(List<String> filesToDelete) {
        for (String filePath : filesToDelete) {
            File file = new File(filePath);
            if (file.exists()) {
                if (file.delete()) {
                    System.out.println("Файл удален: " + filePath);
                } else {
                    System.out.println("Не удалось удалить файл: " + filePath);
                }
            }
        }
    }
}

// Класс GameProgress (должен быть в отдельном файле)
class GameProgress implements Serializable {
    private static final long serialVersionUID = 1L;

    private int health;
    private int weapons;
    private int lvl;
    private double distance;

    public GameProgress(int health, int weapons, int lvl, double distance) {
        this.health = health;
        this.weapons = weapons;
        this.lvl = lvl;
        this.distance = distance;
    }

    @Override
    public String toString() {
        return "GameProgress{" +
                "health=" + health +
                ", weapons=" + weapons +
                ", lvl=" + lvl +
                ", distance=" + distance +
                '}';
    }
}
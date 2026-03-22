package pl.upsanok.tablab1excercise.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.upsanok.tablab1excercise.controllers.dto.Flower;
import pl.upsanok.tablab1excercise.entities.FlowerEntity;
import pl.upsanok.tablab1excercise.entities.GardenEntity;
import pl.upsanok.tablab1excercise.entities.UserEntity;
import pl.upsanok.tablab1excercise.repositories.FlowersRepository;
import pl.upsanok.tablab1excercise.repositories.GardenRepository;
import pl.upsanok.tablab1excercise.repositories.UsersRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class FlowersService {

    private final FlowersRepository flowersRepository;
    private final UsersRepository userRepository;
    private final GardenRepository gardenRepository;

    public List<Flower> getAllFlowers() {
        return flowersRepository.findAll().stream()
                .map(f -> Flower.builder()
                        .id(f.getId())
                        .name(f.getFlowerName())
                        .build())
                .toList();
    }

    public Flower getFavouriteFlowerForUser(String userName) {
        return userRepository.findAll().stream()
                .filter(u -> u.getName().equals(userName))
                .findFirst()
                .map(user -> {
                    FlowerEntity fav = user.getFavouriteFlower();
                    if (fav == null) return Flower.builder().build();

                    return Flower.builder()
                            .id(fav.getId())
                            .name(fav.getFlowerName())
                            .build();
                })
                .orElse(Flower.builder().build());
    }

    public boolean saveFavouriteFlowerFor(String userName, String flowerName) {
        UserEntity user = userRepository.findAll().stream()
                .filter(u -> u.getName().equals(userName))
                .findFirst()
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setName(userName);
                    return userRepository.save(newUser);
                });
        Optional<FlowerEntity> flowerOpt = flowersRepository.findAll().stream()
                .filter(f -> f.getFlowerName().equals(flowerName))
                .findFirst();

        if (flowerOpt.isPresent()) {
            user.setFavouriteFlower(flowerOpt.get());
            userRepository.save(user);
            return true;
        }

        return false;
    }

    public List<Flower> getFlowersInGardenFor(String userName) {
        List<GardenEntity> allGardensAllUsers = gardenRepository.findAll();
        return allGardensAllUsers.stream()
                .filter(gardenEntity -> gardenEntity.getUserEntity().getName().equals(userName))
                .map(garden -> garden.getFlowerEntity())
                .map(flowerEntity -> Flower.builder()
                        .name(flowerEntity.getFlowerName())
                        .id(flowerEntity.getId())
                        .build())
                .toList();
    }

    @Transactional
    public boolean saveFlowerInGardenForUser(String userName, String flowerName) {
        Optional<UserEntity> userOptional = userRepository.findAll().stream()
                .filter(userEntity -> userEntity.getName().equals(userName))
                .findFirst();

        if (userOptional.isEmpty()) {
            UserEntity userEntity = UserEntity.builder().name(userName).build();
            UserEntity user = userRepository.save(userEntity);
            userOptional = Optional.of(user);
        }

        Optional<FlowerEntity> flowerOptional = flowersRepository.findAll().stream()
                .filter(flowerEntity -> flowerEntity.getFlowerName().equals(flowerName))
                .findFirst();

        if (flowerOptional.isPresent() && userOptional.isPresent()) {
            gardenRepository.save(
                    GardenEntity.builder()
                            .flowerEntity(flowerOptional.get())
                            .userEntity(userOptional.get())
                            .build());
            return true;
        }
        throw new IllegalArgumentException("Flower or user not found: " + flowerName + " / " + userName);
    }
}
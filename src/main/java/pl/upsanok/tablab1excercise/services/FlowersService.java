package pl.upsanok.tablab1excercise.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.upsanok.tablab1excercise.controllers.dto.Flower;
import pl.upsanok.tablab1excercise.entities.FlowerEntity;
import pl.upsanok.tablab1excercise.entities.UserEntity;
import pl.upsanok.tablab1excercise.repositories.FlowersRepository;
import pl.upsanok.tablab1excercise.repositories.UsersRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class FlowersService {

    private final FlowersRepository flowersRepository;
    private final UsersRepository userRepository;

    public List<Flower> getAllFlowers() {
        return flowersRepository.findAll().stream()
                .map(f -> Flower.builder()
                        .id(f.getId()) // <-- Dodane ID
                        .name(f.getFlowerName())
                        .build())
                .toList();
    }

    public Flower getFavouriteFlowerForUser(String userName) {
        return userRepository.findAll().stream()
                .filter(u -> u.getName().equals(userName))
                .findFirst()
                .map(user -> flowersRepository.findAll().stream()
                        .filter(f -> f.getUserId() != null && f.getUserId().equals(user.getId()))
                        .findFirst()
                        .map(f -> Flower.builder()
                                .id(f.getId()) // <-- Tutaj kluczowa zmiana
                                .name(f.getFlowerName())
                                .build())
                        .orElse(Flower.builder().build()))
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

        flowersRepository.findAll().stream()
                .filter(f -> f.getUserId() != null && f.getUserId().equals(user.getId()))
                .forEach(f -> {
                    f.setUserId(null);
                    flowersRepository.save(f);
                });

        Optional<FlowerEntity> flowerOpt = flowersRepository.findAll().stream()
                .filter(f -> f.getFlowerName().equals(flowerName))
                .findFirst();

        if (flowerOpt.isPresent()) {
            FlowerEntity flower = flowerOpt.get();
            flower.setUserId(user.getId());
            flowersRepository.save(flower);
            return true;
        }

        return false;
    }
}
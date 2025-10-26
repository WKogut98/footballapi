package com.example.footballapi.Service;

import com.example.footballapi.Model.Manager;
import com.example.footballapi.Repository.ManagerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ManagerService
{
    private static final int PAGE_SIZE = 50;
    private final ManagerRepository managerRepository;

    public List<Manager> getAllManagers(int page)
    {
        return managerRepository.findAllManagers(PageRequest.of(page, PAGE_SIZE));
    }

    public List<Manager> getAllManagersByCountry(String country, int page)
    {
        return managerRepository.findAllManagersByCountry(country, PageRequest.of(page, PAGE_SIZE));
    }

    public Manager addManager(Manager manager)
    {
        return managerRepository.save(manager);
    }

    @Transactional
    public Manager editManager(Manager manager)
    {
        Manager editedManager = managerRepository.findById(manager.getId()).orElseThrow();
        editedManager.setName(manager.getName());
        editedManager.setSurname(manager.getSurname());
        editedManager.setNickname(manager.getNickname());
        editedManager.setBirthday(manager.getBirthday());
        editedManager.setCountry(manager.getCountry());
        editedManager.setTeamId(manager.getTeamId());
        return editedManager;
    }
}

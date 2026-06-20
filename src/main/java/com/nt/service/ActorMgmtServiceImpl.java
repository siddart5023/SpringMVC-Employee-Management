package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nt.entity.ActorEntity;
import com.nt.exception.ActorNotFoundException;
import com.nt.repository.IActorRepository;
import com.nt.vo.ActorVO;

@Service
public class ActorMgmtServiceImpl implements IActorMgmtService {
	
	@Autowired
	private IActorRepository actorRepo;

	@Override
	public List<ActorVO> showAllActors() {
		// use repoService
		List<ActorEntity> listEntities=actorRepo.findAll();
		//convert ListEntities into listvo
		List<ActorVO> listVO=new ArrayList();
		listEntities.forEach(entity->{
			ActorVO vo=new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});
		return listVO ;
	}

	@Override
	public String registerActor(ActorVO vo) {
		// convert VO class object to Entity class obj
		ActorEntity entity=new ActorEntity();
		BeanUtils.copyProperties(vo, entity);
		entity.setCreatedBy(System.getProperty("os.name"));
		//use repo
		int idValue=actorRepo.save(entity).getAid();
		return "Actor Obj is saved with the id value::"+idValue;
	}

	@Override
	public ActorVO showActorById(int id) {
		//Load the Object 
		ActorEntity entity=actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("invalid id"));
		//convert Entity to VO object
		ActorVO vo=new ActorVO();
		BeanUtils.copyProperties(entity, vo);
		return vo;
	}

	@Override
	public String updateActor(ActorVO vo) {
		//Load Actor Object
		ActorEntity entity=actorRepo.findById(vo.getAid()).orElseThrow(()->new ActorNotFoundException("invalid id"));
		//convert VO class object to Entity obj
		BeanUtils.copyProperties(vo, entity);
		//update the object
		actorRepo.save(entity);
		return vo.getAid()+"Actor details are updated";
	}

	@Override
	public String deleteActor(int id) {
		//Load Actor Object
		ActorEntity entity=actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("invalid id"));
		//delete the object
		actorRepo.delete(entity);
		return id+"Actor is deleted";
	}

	@Override
	public Page showAllActorsByPagination(Pageable pageable) {
		//use Repo
		Page<ActorEntity> pageEntity=actorRepo.findAll(pageable);
		//Convert List of Entities to List Vo
		List<ActorVO> listVO=new ArrayList<ActorVO>();
		List<ActorEntity> listEntity=pageEntity.getContent();
		listEntity.forEach(entity->{
			ActorVO vo=new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});
		//Convert Page<ActorEntity> obj to Page<ActorVo> object
		Page<ActorVO> pageVO=new PageImpl<ActorVO>(listVO, pageable, actorRepo.count());
		
		return pageVO;
	}

}

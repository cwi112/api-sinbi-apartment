package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.Complain;
import com.wonil.sinbiapartment.entity.ComplainComments;
import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.exception.CCheckAdminException;
import com.wonil.sinbiapartment.model.ListResult;
import com.wonil.sinbiapartment.model.complaincomments.ComplainCommentsItem;
import com.wonil.sinbiapartment.model.complaincomments.ComplainCommentsRequest;
import com.wonil.sinbiapartment.repository.ComplainCommentsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ComplainCommentsService {
    private final ComplainCommentsRepository complainCommentsRepository;

    /**
     * 민원 게시글에 대한 댓글 작성하기
     *
     * @param resident 회원 시퀀스
     * @param complain 민원 게시글 시퀀스
     * @param request 댓글 작성 Model
     */
    public void setComplainComments(Resident resident, Complain complain, ComplainCommentsRequest request) {
        ComplainComments complainComments = new ComplainComments.ServiceCounterCommentsBuilder(resident, complain, request).build();

        complainCommentsRepository.save(complainComments);
    }

    /**
     * 민원 게시글 시퀀스를 받아 해당 댓글 가져오기
     *
     * @param complainId
     * @return
     */
    public ListResult<ComplainCommentsItem> getComplainComments(long complainId) {
        List<ComplainComments> complainComments = complainCommentsRepository.findAllByComplain_IdOrderByIdDesc(complainId);
        List<ComplainCommentsItem> result = new LinkedList<>();

        complainComments.forEach(complainComment -> {
            ComplainCommentsItem complainCommentsItem = new ComplainCommentsItem.ComplainCommentsItemBuilder(complainComment).build();
            result.add(complainCommentsItem);
        });
        return ListConvertService.settingResult(result);
    }


}

package com.samhcoco.spring.grpc.springgrpc.employee;

import com.samhcoco.spring.grpc.employeeinfo.proto.EmployeeEmploymentLengthAndSalary;
import com.samhcoco.spring.grpc.employeeinfo.proto.EmployeeList;
import com.samhcoco.spring.grpc.employeeinfo.proto.EmployeeServiceGrpc;
import com.samhcoco.spring.grpc.employeeinfo.proto.EmploymentLengthAndSalaryList;
import com.samhcoco.spring.grpc.springgrpc.util.DateUtil;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
public class EmployeeServiceImpl extends EmployeeServiceGrpc.EmployeeServiceImplBase {

    @Override
    public void listEmploymentLengthsAndSalaries(EmployeeList request, StreamObserver<EmploymentLengthAndSalaryList> responseObserver) {
        List<EmployeeEmploymentLengthAndSalary> employeeInfo =  request.getEmployeesList().stream()
                .map(e -> {
                    return EmployeeEmploymentLengthAndSalary.newBuilder()
                            .setId(e.getId())
                            .setFirstName(e.getFirstName())
                            .setLastName(e.getLastName())
                            .setSalary(e.getSalary())
                            .setYearsEmployed(DateUtil.yearsBetween(e.getDateJoined(), e.getDateLeft()))
                            .build();
                }).toList();


        responseObserver.onNext(EmploymentLengthAndSalaryList.newBuilder()
                                                             .addAllEmploymentLengthsAndSalaries(employeeInfo)
                                                             .build());

        responseObserver.onCompleted();
    }
}

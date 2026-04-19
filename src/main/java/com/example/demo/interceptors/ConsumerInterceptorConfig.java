package com.example.demo.interceptors;

import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerInterceptor;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.OffsetAndMetadata;
import org.apache.kafka.common.TopicPartition;

import com.example.demo.model.Order;

public class ConsumerInterceptorConfig implements ConsumerInterceptor<String, Order> {

    @Override
    public ConsumerRecords<String, Order> onConsume(ConsumerRecords<String, Order> records) {

        records.forEach(record ->
            System.out.println("[Consumer Interceptor] " + record.value())
        );

        return records;
    }

    @Override
    public void close() {}

	@Override
	public void configure(Map<String, ?> configs) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onCommit(Map<TopicPartition, OffsetAndMetadata> offsets) {
		// TODO Auto-generated method stub
		
	}
}
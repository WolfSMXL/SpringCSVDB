package org.test.mdm;

import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.validation.BindException;
import org.test.mdm.ro.Order;

public class OrderSetMapper implements FieldSetMapper {
    @Override
    public Order mapFieldSet(FieldSet fieldSet) throws BindException {
        return new Order(fieldSet.readInt("order_id"), fieldSet.readString("customer_name"),
                fieldSet.readDate("order_date"), fieldSet.readInt("amount"), false);
    }
}

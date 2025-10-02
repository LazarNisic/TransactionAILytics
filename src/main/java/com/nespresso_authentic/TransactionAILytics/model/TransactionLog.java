package com.nespresso_authentic.TransactionAILytics.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transaction_log")
public class TransactionLog {
    @Id
    @Column(name = "trl_id")
    private Long trl_id;

    @Column(name = "trl_business_date")
    private LocalDate trl_business_date;

    @Column(name = "trl_appr_id")
    private BigDecimal trl_appr_id;

    @Column(name = "trl_tsc_code")
    private BigDecimal trl_tsc_code;

    @Column(name = "trl_tqu_id")
    private String trl_tqu_id;

    @Column(name = "trl_tcg_id")
    private BigDecimal trl_tcg_id;

    @Column(name = "trl_tty_id")
    private BigDecimal trl_tty_id;

    @Column(name = "trl_function_code")
    private BigDecimal trl_function_code;

    @Column(name = "trl_message_reason_code")
    private BigDecimal trl_message_reason_code;

    @Column(name = "trl_stan")
    private String trl_stan;

    @Column(name = "trl_rrn")
    private String trl_rrn;

    @Column(name = "trl_amt_completed")
    private BigDecimal trl_amt_completed;

    @Column(name = "trl_amt_completed_prev_txn")
    private BigDecimal trl_amt_completed_prev_txn;

    @Column(name = "trl_amt_txn")
    private BigDecimal trl_amt_txn;

    @Column(name = "trl_amt_cardholder_billing")
    private BigDecimal trl_amt_cardholder_billing;

    @Column(name = "trl_amt_cardholder_billing_fee")
    private BigDecimal trl_amt_cardholder_billing_fee;

    @Column(name = "trl_conversion_rate_cardholder")
    private BigDecimal trl_conversion_rate_cardholder;

    @Column(name = "trl_txn_cur_iso_id")
    private BigDecimal trl_txn_cur_iso_id;

    @Column(name = "trl_card_billing_cur_iso_id")
    private BigDecimal trl_card_billing_cur_iso_id;

    @Column(name = "trl_pan_cty_iso_id")
    private BigDecimal trl_pan_cty_iso_id;

    @Column(name = "trl_pan")
    private String trl_pan;

    @Column(name = "trl_card_type")
    private String trl_card_type;

    @Column(name = "trl_card_sequence_nbr")
    private BigDecimal trl_card_sequence_nbr;

    @Column(name = "trl_date_expiry")
    private String trl_date_expiry;

    @Column(name = "trl_card_track_nbr")
    private BigDecimal trl_card_track_nbr;

    @Column(name = "trl_card_track_data")
    private String trl_card_track_data;

    @Column(name = "trl_card_issuer_ref_data")
    private String trl_card_issuer_ref_data;

    @Column(name = "trl_pin_retry_count")
    private BigDecimal trl_pin_retry_count;

    @Column(name = "trl_card_status_code")
    private String trl_card_status_code;

    @Column(name = "trl_acqr_cty_iso_id")
    private BigDecimal trl_acqr_cty_iso_id;

    @Column(name = "trl_acqr_inst_id")
    private String trl_acqr_inst_id;

    @Column(name = "trl_mcc_id")
    private BigDecimal trl_mcc_id;

    @Column(name = "trl_card_acceptor_mbc_id")
    private BigDecimal trl_card_acceptor_mbc_id;

    @Column(name = "trl_card_acpt_terminal_ident")
    private String trl_card_acpt_terminal_ident;

    @Column(name = "trl_card_acpt_ident_code")
    private String trl_card_acpt_ident_code;

    @Column(name = "trl_card_acpt_name_location")
    private String trl_card_acpt_name_location;

    @Column(name = "trl_authorised_by")
    private String trl_authorised_by;

    @Column(name = "trl_approval_code")
    private String trl_approval_code;

    @Column(name = "trl_action_response_code")
    private BigDecimal trl_action_response_code;

    @Column(name = "trl_post_completion_code")
    private String trl_post_completion_code;

    @Column(name = "trl_match_flag")
    private String trl_match_flag;

    @Column(name = "trl_service_code")
    private BigDecimal trl_service_code;

    @Column(name = "trl_standin_reason_indicator")
    private BigDecimal trl_standin_reason_indicator;

    @Column(name = "trl_authorization_life_cycle")
    private BigDecimal trl_authorization_life_cycle;

    @Column(name = "trl_message_nbr")
    private BigDecimal trl_message_nbr;

    @Column(name = "trl_orig_txn_message_type")
    private String trl_orig_txn_message_type;

    @Column(name = "trl_orig_txn_stan")
    private String trl_orig_txn_stan;

    @Column(name = "trl_orig_txn_acqr_inst_id")
    private String trl_orig_txn_acqr_inst_id;

    @Column(name = "trl_orig_txn_frd_rev_inst_id")
    private String trl_orig_txn_frd_rev_inst_id;

    @Column(name = "trl_orig_txn_cur_iso_id")
    private BigDecimal trl_orig_txn_cur_iso_id;

    @Column(name = "trl_orig_txn_approval_code")
    private String trl_orig_txn_approval_code;

    @Column(name = "trl_orig_txn_business_date")
    private LocalDate trl_orig_txn_business_date;

    @Column(name = "trl_orig_txn_amt")
    private BigDecimal trl_orig_txn_amt;

    @Column(name = "trl_frd_rev_inst_id")
    private String trl_frd_rev_inst_id;

    @Column(name = "trl_account_type_1_atp_id")
    private BigDecimal trl_account_type_1_atp_id;

    @Column(name = "trl_account_1_acn_id")
    private String trl_account_1_acn_id;

    @Column(name = "trl_account_1_balance_date")
    private LocalDate trl_account_1_balance_date;

    @Column(name = "trl_account_1_max_available")
    private BigDecimal trl_account_1_max_available;

    @Column(name = "trl_account_1_spent_amount")
    private BigDecimal trl_account_1_spent_amount;

    @Column(name = "trl_account_1_balance_data")
    private String trl_account_1_balance_data;

    @Column(name = "trl_account_type_2_atp_id")
    private BigDecimal trl_account_type_2_atp_id;

    @Column(name = "trl_account_2_acn_id")
    private String trl_account_2_acn_id;

    @Column(name = "trl_account_2_balance_date")
    private LocalDate trl_account_2_balance_date;

    @Column(name = "trl_account_2_max_available")
    private BigDecimal trl_account_2_max_available;

    @Column(name = "trl_account_2_spent_amount")
    private BigDecimal trl_account_2_spent_amount;

    @Column(name = "trl_account_2_balance_data")
    private String trl_account_2_balance_data;

    @Column(name = "trl_prev_txn_same_period")
    private String trl_prev_txn_same_period;

    @Column(name = "trl_prev_txn_trl_id")
    private BigDecimal trl_prev_txn_trl_id;

    @Column(name = "trl_prev_txn_tsc_code")
    private BigDecimal trl_prev_txn_tsc_code;

    @Column(name = "trl_prev_txn_tqu_id")
    private String trl_prev_txn_tqu_id;

    @Column(name = "trl_additional_response_data")
    private String trl_additional_response_data;

    @Column(name = "trl_txn_status")
    private String trl_txn_status;

    @Column(name = "trl_referral_conf_data")
    private String trl_referral_conf_data;

    @Column(name = "trl_addnl_action_codes")
    private String trl_addnl_action_codes;

    @Column(name = "trl_custom_data", columnDefinition = "VARCHAR(4000)")
    private String trl_custom_data;

    @Column(name = "trl_card_data_input_cpblty")
    private String trl_card_data_input_cpblty;

    @Column(name = "trl_cardholder_authent_cpblty")
    private String trl_cardholder_authent_cpblty;

    @Column(name = "trl_card_capture_cpblty")
    private String trl_card_capture_cpblty;

    @Column(name = "trl_operating_environment")
    private String trl_operating_environment;

    @Column(name = "trl_cardholder_present_ind")
    private String trl_cardholder_present_ind;

    @Column(name = "trl_card_present_ind")
    private String trl_card_present_ind;

    @Column(name = "trl_card_data_input_mode")
    private String trl_card_data_input_mode;

    @Column(name = "trl_cardholder_authent_method")
    private String trl_cardholder_authent_method;

    @Column(name = "trl_cardholder_authent_entity")
    private String trl_cardholder_authent_entity;

    @Column(name = "trl_card_data_output_cpblty")
    private String trl_card_data_output_cpblty;

    @Column(name = "trl_terminal_output_cpblty")
    private String trl_terminal_output_cpblty;

    @Column(name = "trl_pin_capture_cpblty")
    private String trl_pin_capture_cpblty;

    @Column(name = "trl_dest_stan")
    private String trl_dest_stan;

    @Column(name = "trl_origin_ich_name")
    private String trl_origin_ich_name;

    @Column(name = "trl_dest_ich_name")
    private String trl_dest_ich_name;

    @Column(name = "trl_aux_message_type")
    private BigDecimal trl_aux_message_type;

    @Column(name = "trl_origin_fep_nbr")
    private BigDecimal trl_origin_fep_nbr;

    @Column(name = "trl_auth_data")
    private String trl_auth_data;

    @Column(name = "trl_product_code")
    private String trl_product_code;

    @Column(name = "trl_rvrsl_type")
    private BigDecimal trl_rvrsl_type;

    @Column(name = "trl_iss_charge_id")
    private String trl_iss_charge_id;

    @Column(name = "trl_iss_charge_amt")
    private BigDecimal trl_iss_charge_amt;

    @Column(name = "trl_acq_charge_id")
    private String trl_acq_charge_id;

    @Column(name = "trl_acq_charge_amt")
    private BigDecimal trl_acq_charge_amt;

    @Column(name = "trl_tac_acc_seq")
    private BigDecimal trl_tac_acc_seq;

    @Column(name = "trl_bpm_bill_seq")
    private BigDecimal trl_bpm_bill_seq;

    @Column(name = "trl_effective_tqu_id")
    private String trl_effective_tqu_id;

    @Column(name = "trl_origin_iap_name")
    private String trl_origin_iap_name;

    @Column(name = "trl_dest_iap_name")
    private String trl_dest_iap_name;

    @Column(name = "trl_message_type")
    private String trl_message_type;

    @Column(name = "trl_card_adnl_status_code")
    private String trl_card_adnl_status_code;

    @Column(name = "trl_acn_status_code")
    private String trl_acn_status_code;

    @Column(name = "trl_part_no")
    private BigDecimal trl_part_no;

    @Column(name = "trl_session")
    private String trl_session;

    @Column(name = "trl_transaction_id")
    private String trl_transaction_id;

    @Column(name = "trl_location_logged")
    private String trl_location_logged;

    @Column(name = "trl_authentic_msg_ref")
    private String trl_authentic_msg_ref;

    @Column(name = "trl_txn_to_settle_rate")
    private BigDecimal trl_txn_to_settle_rate;

    @Column(name = "trl_cardbilling_to_settle_rate")
    private BigDecimal trl_cardbilling_to_settle_rate;

    @Column(name = "trl_amt_settle")
    private BigDecimal trl_amt_settle;

    @Column(name = "trl_settle_cur_iso_id")
    private BigDecimal trl_settle_cur_iso_id;

    @Column(name = "trl_amt_account")
    private BigDecimal trl_amt_account;

    @Column(name = "trl_account_cur_iso_id")
    private BigDecimal trl_account_cur_iso_id;

    @Column(name = "trl_settle_to_account_rate")
    private BigDecimal trl_settle_to_account_rate;

    @Column(name = "trl_amt_merch_settle")
    private BigDecimal trl_amt_merch_settle;

    @Column(name = "trl_merch_settle_cur_iso_id")
    private BigDecimal trl_merch_settle_cur_iso_id;

    @Column(name = "trl_settle_to_mer_settle_rate")
    private BigDecimal trl_settle_to_mer_settle_rate;

    @Column(name = "trl_acq_name")
    private String trl_acq_name;

    @Column(name = "trl_time_zone")
    private String trl_time_zone;

    @Column(name = "trl_origin_result_code")
    private String trl_origin_result_code;

    @Column(name = "trl_destination_result_code")
    private String trl_destination_result_code;

    @Column(name = "trl_fractals_bridge_sent")
    private String trl_fractals_bridge_sent;

    @Column(name = "trl_external_transaction_id")
    private String trl_external_transaction_id;

    @Column(name = "trl_deo_name")
    private String trl_deo_name;

    @Column(name = "trl_deo_org_name")
    private String trl_deo_org_name;

    @Column(name = "trl_acq_org_name")
    private String trl_acq_org_name;

    @Column(name = "trl_iss_name")
    private String trl_iss_name;

    @Column(name = "trl_iss_org_name")
    private String trl_iss_org_name;

    @Column(name = "trl_message_uid")
    private String trl_message_uid;

    @Column(name = "trl_crd_retain_ind")
    private String trl_crd_retain_ind;

    @Column(name = "trl_datetime_local_txn")
    private LocalDateTime trl_datetime_local_txn;

    @Column(name = "trl_datetime_transmission")
    private LocalDateTime trl_datetime_transmission;

    @Column(name = "trl_date_capture")
    private LocalDateTime trl_date_capture;

    @Column(name = "trl_dest_reply_time")
    private LocalDateTime trl_dest_reply_time;

    @Column(name = "trl_dest_request_time")
    private LocalDateTime trl_dest_request_time;

    @Column(name = "trl_system_timestamp")
    private LocalDateTime trl_system_timestamp;

    @Column(name = "trl_last_update_ts")
    private LocalDateTime trl_last_update_ts;

    @Column(name = "trl_pan_eky_id")
    private BigDecimal trl_pan_eky_id;

    @Column(name = "trl_account_1_acn_id_eky_id")
    private BigDecimal trl_account_1_acn_id_eky_id;

    @Column(name = "trl_account_2_acn_id_eky_id")
    private BigDecimal trl_account_2_acn_id_eky_id;

    @Column(name = "trl_card_track_data_eky_id")
    private BigDecimal trl_card_track_data_eky_id;

    @Column(name = "trl_custom_data_eky_id")
    private BigDecimal trl_custom_data_eky_id;

    @Column(name = "trl_cust_number")
    private String trl_cust_number;

    @Column(name = "trl_dcc_outcome")
    private String trl_dcc_outcome;

    @Column(name = "trl_dcc_orig_amount")
    private BigDecimal trl_dcc_orig_amount;

    @Column(name = "trl_dcc_orig_cur_iso_id")
    private BigDecimal trl_dcc_orig_cur_iso_id;

    @Column(name = "trl_dcc_conv_rate_excl_markup")
    private BigDecimal trl_dcc_conv_rate_excl_markup;

    @Column(name = "trl_dcc_conv_rate_incl_markup")
    private BigDecimal trl_dcc_conv_rate_incl_markup;

    @Column(name = "trl_dcc_conv_amt_excl_markup")
    private BigDecimal trl_dcc_conv_amt_excl_markup;

    @Column(name = "trl_dcc_conv_amt_incl_markup")
    private BigDecimal trl_dcc_conv_amt_incl_markup;

    @Column(name = "trl_dcc_conv_cur_iso_id")
    private BigDecimal trl_dcc_conv_cur_iso_id;

    @Column(name = "trl_routing_list")
    private String trl_routing_list;

    @Column(name = "trl_amt_other")
    private BigDecimal trl_amt_other;

    @Column(name = "trl_terminal_attendance")
    private String trl_terminal_attendance;
}

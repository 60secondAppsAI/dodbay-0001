
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Accounts</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAccounts = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAccounts">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Account</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AccountId" type="text" placeholder="Enter AccountId" v-model="accountToAdd.accountId"></base-input>
  <base-input label="Balance" type="text" placeholder="Enter Balance" v-model="accountToAdd.balance"></base-input>
  <base-input label="AccountStatus" type="text" placeholder="Enter AccountStatus" v-model="accountToAdd.accountStatus"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Accounts</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="accounts" :row-key="record => record.AccountId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="accountId" slot-scope="dataIndex">
	              	<router-link  :to="`/account/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <AccountPictureView :accounts="accounts" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import AccountService from "../services/AccountService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AccountPictureView from './AccountPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const accountsColumns = [
  "accountId",
  "accountId"
]

export default {
  props: {
    accounts: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    AccountPictureView
  },

  data() {
    return {
      modalAccounts: false,
        isTableView: false,

      columns: [
        {
          title: 'Account Id',
		dataIndex: 'accountId',
          visible: true,
          scopedSlots: { customRender: 'accountId' },
          sorter: true
          //sorter: (a, b) => a.accountId - b.accountId,
          //sorter: (a, b) => a.accountId.localeCompare(b.accountId),
        },
        {
          title: 'Balance',
		dataIndex: 'balance',
          visible: true,
          scopedSlots: { customRender: 'balance' },
          sorter: true
          //sorter: (a, b) => a.balance - b.balance,
          //sorter: (a, b) => a.balance.localeCompare(b.balance),
        },
        {
          title: 'Account Status',
		dataIndex: 'accountStatus',
          visible: true,
          scopedSlots: { customRender: 'accountStatus' },
          sorter: true
          //sorter: (a, b) => a.accountStatus - b.accountStatus,
          //sorter: (a, b) => a.accountStatus.localeCompare(b.accountStatus),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} accounts`,
			},

			accounts: [],
			accountToAdd: {},

			accountsTable: {
				columns: [...accountsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'accountId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForAccountsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderAccountsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let accountsTableData = [];
			for (let i = 0; i < this.accounts.length; i++) {
				accountsTableData.push({
					id: i,
					accountId: this.accounts[i].accountId,
					accountId: this.accounts[i].accountId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-accounts', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToAccountDetail(id) {
	      this.$router.push({ name: 'AccountDetail', params: { accountId: id.toString() }})
	    },
	    routingToItemDetail(id) {
	      this.$router.push({ name: 'ItemDetail', params: { itemId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToAuctionDetail(id) {
	      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToItemCategoryDetail(id) {
	      this.$router.push({ name: 'ItemCategoryDetail', params: { itemCategoryId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToShippingDetail(id) {
	      this.$router.push({ name: 'ShippingDetail', params: { shippingId: id.toString() }})
	    },
	    routingToCartDetail(id) {
	      this.$router.push({ name: 'CartDetail', params: { cartId: id.toString() }})
	    },
	    routingToCartItemDetail(id) {
	      this.$router.push({ name: 'CartItemDetail', params: { cartItemId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToWishlistItemDetail(id) {
	      this.$router.push({ name: 'WishlistItemDetail', params: { wishlistItemId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToTicketResponseDetail(id) {
	      this.$router.push({ name: 'TicketResponseDetail', params: { ticketResponseId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalAccounts = false;
	
	      const currentDate = new Date().getTime();
	      this.accountToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.accountToAdd);
	      console.log(jsonData);
	      
	      const res = await AccountService.addAccount(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderAccountsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.account-link {
	color: #11ba81;
}

</style>
